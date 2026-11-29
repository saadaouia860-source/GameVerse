(() => {
  if (window.__gameVerseAssistantLoaded) return;
  window.__gameVerseAssistantLoaded = true;
  const css = document.createElement('link');
  css.rel = 'stylesheet';
  css.href = '/css/assistant.css';
  document.head.appendChild(css);

  const root = document.createElement('div');
  root.id = 'gv-assistant-root';
  root.innerHTML = `
    <button class="gv-assistant-launcher" id="gvAssistantOpen" aria-label="Open GameVerse AI assistant">
      <span class="gv-launcher-spark">✦</span><span class="gv-launcher-label">Ask GameVerse AI</span>
    </button>
    <section class="gv-chat-panel" id="gvChatPanel" aria-label="GameVerse AI chat" aria-hidden="true">
      <header class="gv-chat-header">
        <div class="gv-ai-avatar">G<span>✦</span></div>
        <div class="gv-ai-heading"><strong>GameVerse AI</strong><small><i></i> Your gaming sidekick</small></div>
        <button class="gv-icon-button" id="gvChatMinimize" aria-label="Minimize chat">−</button>
      </header>
      <div class="gv-chat-body" id="gvChatBody">
        <div class="gv-welcome">
          <span class="gv-welcome-kicker">WELCOME TO YOUR GAMEVERSE</span>
          <h3>Hey, player. 👋<br>What are we playing today?</h3>
          <p>Ask me about games, discover your next favorite, or get help using GameVerse.</p>
          <div class="gv-suggestions">
            <button data-prompt="Recommend 3 great open-world games">🌍 Open-world games</button>
            <button data-prompt="What can I do with GameVerse?">✨ Explore GameVerse</button>
            <button data-prompt="Recommend a good co-op game">🎮 Co-op picks</button>
          </div>
        </div>
      </div>
      <form class="gv-chat-form" id="gvChatForm">
        <textarea id="gvChatInput" rows="1" maxlength="1000" placeholder="Ask about games or GameVerse..." aria-label="Your message"></textarea>
        <button type="submit" id="gvChatSend" aria-label="Send message">➤</button>
      </form>
      <div class="gv-chat-foot">AI can make mistakes · Game data powered by RAWG</div>
    </section>`;
  document.body.appendChild(root);

  const panel = document.getElementById('gvChatPanel');
  const body = document.getElementById('gvChatBody');
  const input = document.getElementById('gvChatInput');
  const form = document.getElementById('gvChatForm');
  const send = document.getElementById('gvChatSend');
  const history = [];
  const escapeHtml = value => String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
  const formatMessage = value => escapeHtml(value).replace(/^### (.*)$/gm,'<strong class="gv-md-heading">$1</strong>').replace(/\*\*(.*?)\*\*/g,'<strong>$1</strong>').replace(/`([^`]+)`/g,'<code>$1</code>').replace(/^[-•] (.*)$/gm,'<span class="gv-md-bullet">• $1</span>').replace(/\n/g,'<br>');
  const open = () => { panel.classList.add('gv-chat-open'); panel.setAttribute('aria-hidden','false'); input.focus(); };
  const close = () => { panel.classList.remove('gv-chat-open'); panel.setAttribute('aria-hidden','true'); };
  document.getElementById('gvAssistantOpen').addEventListener('click', open);
  document.getElementById('gvChatMinimize').addEventListener('click', close);
  document.querySelectorAll('.gv-suggestions button').forEach(button => button.addEventListener('click', () => { input.value = button.dataset.prompt; form.requestSubmit(); }));
  const scrollDown = () => { body.scrollTop = body.scrollHeight; };
  function addMessage(role, text) {
    const item = document.createElement('div');
    item.className = 'gv-message gv-message-' + role;
    item.innerHTML = '<div class="gv-message-bubble">' + formatMessage(text) + '</div>';
    body.appendChild(item); scrollDown(); return item;
  }
  function addRecommendations(items) {
    if (!items?.length) return;
    const wrap = document.createElement('div');
    wrap.className = 'gv-recommendations';
    wrap.innerHTML = '<div class="gv-rec-heading">PICKS FOR YOUR NEXT SESSION</div>' + items.map(game => `
      <article class="gv-rec-card">
        <img src="${escapeHtml(game.image || '')}" alt="" loading="lazy" onerror="this.style.display='none'">
        <div class="gv-rec-info"><strong>${escapeHtml(game.name)}</strong><span>★ ${Number(game.rating || 0).toFixed(1)} · ${escapeHtml(game.reason)}</span>
        <a href="/game.html?id=${encodeURIComponent(game.id)}" class="gv-view-game">View game <b>↗</b></a></div>
      </article>`).join('');
    body.appendChild(wrap); scrollDown();
  }
  async function ask(question) {
    addMessage('user', question);
    const pending = document.createElement('div');
    pending.className = 'gv-message gv-message-assistant';
    pending.innerHTML = '<div class="gv-message-bubble gv-typing"><i></i><i></i><i></i></div>';
    body.appendChild(pending); scrollDown(); send.disabled = true;
    try {
      const response = await fetch('/api/assistant/chat', {
        method: 'POST', headers: {'Content-Type':'application/json'},
        body: JSON.stringify({message: question, history: history.slice(-8)})
      });
      const data = await response.json();
      if (!response.ok) throw new Error(data.message || data.error || 'The assistant is unavailable right now.');
      pending.remove();
      addMessage('assistant', data.message || 'Let’s find your next game.');
      addRecommendations(data.recommendations);
      history.push({role:'user',content:question},{role:'assistant',content:data.message || ''});
    } catch (error) {
      pending.remove(); addMessage('assistant', error.message || 'Something went wrong. Please try again.');
    } finally { send.disabled = false; input.focus(); }
  }
  form.addEventListener('submit', event => {
    event.preventDefault(); const question = input.value.trim();
    if (!question || send.disabled) return; input.value = ''; ask(question);
  });
  input.addEventListener('keydown', event => {
    if (event.key === 'Enter' && !event.shiftKey) { event.preventDefault(); form.requestSubmit(); }
  });
})();