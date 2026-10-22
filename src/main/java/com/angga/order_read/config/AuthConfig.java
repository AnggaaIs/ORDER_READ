package com.angga.order_read.config;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class AuthConfig implements WebMvcConfigurer {

  public static final String CLAIMS_ATTRIBUTE = "dataUser";

  private final SecretKey key;

  public AuthConfig(@Value("${app.jwt.secret}") String secret) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
  }

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(new HandlerInterceptor() {
      @Override
      public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) {
        String header = req.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token tidak dikirim");
        }

        Claims claims;
        try {
          claims = Jwts.parser().verifyWith(key).build()
              .parseSignedClaims(header.substring(7)).getPayload();
        } catch (JwtException e) {
          throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token tidak valid");
        }

        req.setAttribute(CLAIMS_ATTRIBUTE, claims);
        return true;
      }
    }).addPathPatterns("/api/**");
  }
}
