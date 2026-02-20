package com.pruthvi.demo.securityservice;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.pruthvi.demo.entity.UserInfo;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private String SECRET_KEY = "cnqJ7l-ev4foh8IY5OX-vM3DMyJQVgCv41Q3wjygZJBsiTE2_lGirD-E9i3eah1f6_yASb-WABIPq4IIgk1iiNnjSV4hJbQk4XGAHVePB7BAho1luhpSBW0EL3h9JOFvwgISrWHf5qv6aaNtT0KJWfg-saSNEnf_qkV4Mt5abFRLBBVivSBExntYuhC3Ft3LlUnKo3De3f-yyWYx4COx8PwH9JWTDXcCyL0sG7osQQUwhg6pjHD6CxTibkhjNbA5f-4N6QEEfhEdMwnE2ljXHVbqZY3v27KrVJ7uVpD7qW-QerGAhoSUhZFGQtSp_Mbxx4c6IDTwNdeZDr5vkQRiBw";

	public String generateToken(UserInfo userInfo) {
		Map<String,Object> claims = new HashMap<>();
		claims.put("USER_DETAILS", userInfo);  
		String token = Jwts.builder().claims().add(claims)
				.subject(userInfo.getEmail())
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + (1000 * 60 * 60 * 2))).and().signWith(getSigningKey())
				.compact();
		return token;
	}

	private SecretKey getSigningKey() {
		byte[] keyBytes = Decoders.BASE64URL.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	public String extractUserName(String token) {
		return extractClamin(token, Claims::getSubject);
	}

	public Boolean isValidToken(String token, UserDetails user) {
		String userName = extractUserName(token);
		System.out.println("UserDetais ::" + user.getUsername() + " ,,,," + user);
		return (userName.equals(user.getUsername()) && !isTokenExpired(token));
	}

	public boolean isTokenExpired(String token) {
		var expirationTime = extractClamin(token, Claims::getExpiration);
		var isTokenValid = expirationTime.before(new Date());
		return isTokenValid;
	}

	public <T> T extractClamin(String token, Function<Claims, T> resolver) {
		Claims claimns = extractAllClamins(token);
		System.out.println("All Clamins :::: " + claimns);
		return resolver.apply(claimns);
	}

	public Claims extractAllClamins(String token) {
		return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload();
	}
}
