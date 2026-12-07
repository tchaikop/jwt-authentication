package com.tchaikop.jwtboard.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

// 토큰을 생성하는 클래스
@Component
public class JWTUtil {

	private final SecretKey key;
	private final long expiration;

	public JWTUtil(
			@Value("${jwt.secret}") String secret,
			@Value("${jwt.expiration}") long expiration) {
		// this.key = null; // 다음 단계에서 키 생성 로직으로 채우기
		// this.expiration = expiration;
		
		this.key = Keys.hmacShaKeyFor(
				secret.getBytes(StandardCharsets.UTF_8));
		this.expiration = expiration;
	}
	
	public String createToken(String username, String role) {
		
		Date now = new Date();//현재시간
		Date expiredDate = new Date( now.getTime() + expiration);//현재시간+30분
		
		return Jwts.builder()
				.subject(username)  //tiger
				.claim("role",role)  //user
				.issuedAt(now)
				.expiration(expiredDate)
				.signWith(key)
				.compact();
		
	}
		public Claims getclaims(String token) {
			return Jwts.parser()
					.verifyWith(key)
					.build()
					.parseSignedClaims(token)
					.getPayload();
					
		}
		//토큰 검증 후에 토큰에서 user와 role  추출
		public String getUsername(String token) {
			return getclaims(token).getSubject();
		}
		
		public String getRole(String token) {
			return getclaims(token).get("role",String.class);
		}
}