package com.gameverse.entity;
import java.time.LocalDateTime;import java.util.Collection;import java.util.List;
import org.springframework.security.core.GrantedAuthority;import org.springframework.security.core.authority.SimpleGrantedAuthority;import org.springframework.security.core.userdetails.UserDetails;
import jakarta.persistence.*;import lombok.Getter;import lombok.NoArgsConstructor;import lombok.Setter;
@Entity @Table(name="users",uniqueConstraints={@UniqueConstraint(name="uk_users_email",columnNames="email"),@UniqueConstraint(name="uk_users_username",columnNames="username")})
@Getter @Setter @NoArgsConstructor
public class User implements UserDetails {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=40) private String username;
 @Column(nullable=false,length=120) private String email;
 @Column(nullable=false) private String password;
 @Column(length=500) private String bio;@Column(length=500) private String avatarUrl;
 @Column(nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist void onCreate(){createdAt=LocalDateTime.now();}
 @Override public Collection<? extends GrantedAuthority> getAuthorities(){return List.of(new SimpleGrantedAuthority("ROLE_USER"));}
 @Override public String getUsername(){return email;}
 public String getDisplayName(){return username;}
 @Override public boolean isAccountNonExpired(){return true;}@Override public boolean isAccountNonLocked(){return true;}
 @Override public boolean isCredentialsNonExpired(){return true;}@Override public boolean isEnabled(){return true;}
}