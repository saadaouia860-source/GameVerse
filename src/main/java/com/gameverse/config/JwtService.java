package com.gameverse.config;
import java.util.Date;import javax.crypto.SecretKey;import org.springframework.beans.factory.annotation.Value;import org.springframework.security.core.userdetails.UserDetails;import org.springframework.stereotype.Service;
import io.jsonwebtoken.*;import io.jsonwebtoken.security.Keys;import io.jsonwebtoken.io.Decoders;
@Service
public class JwtService {
 private final SecretKey key;private final long expirationMs;
 public JwtService(@Value("${security.jwt.secret}") String secret,@Value("${security.jwt.expiration-ms}") long expirationMs){this.key=Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));this.expirationMs=expirationMs;}
 public String generateToken(UserDetails user){Date now=new Date();return Jwts.builder().subject(user.getUsername()).issuedAt(now).expiration(new Date(now.getTime()+expirationMs)).signWith(key).compact();}
 public String extractUsername(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();}
 public boolean isValid(String token,UserDetails user){try{return extractUsername(token).equals(user.getUsername())&&Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getExpiration().after(new Date());}catch(JwtException|IllegalArgumentException ex){return false;}}
}