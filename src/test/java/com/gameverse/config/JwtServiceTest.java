package com.gameverse.config;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
class JwtServiceTest {
 @Test void generatedTokenCanBeValidatedForItsSubject(){
  String secret="R2FtZVZlcnNlLURldmVsb3BtZW50LVNlY3JldC1LZXktMjAyNi1FeGFtcGxlIQ==";
  JwtService service=new JwtService(secret,3600000L);
  var principal=User.withUsername("player@example.com").password("not-used").roles("USER").build();
  String token=service.generateToken(principal);
  assertEquals("player@example.com",service.extractUsername(token));
  assertTrue(service.isValid(token,principal));
 }
}