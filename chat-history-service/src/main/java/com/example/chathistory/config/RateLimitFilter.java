package com.example.chathistory.config;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.Refill;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("deprecation")
@Component
public class RateLimitFilter extends OncePerRequestFilter {

  @Value("${app.rate-limit.capacity:100}")
  private long capacity;

  @Value("${app.rate-limit.refill-seconds:60}")
  private long refillSeconds;

  private final Map<String, Bucket> cache = new ConcurrentHashMap<>();

  private Bucket createBucket() {
    Refill refill = Refill.intervally(capacity, Duration.ofSeconds(refillSeconds));
    Bandwidth limit = Bandwidth.classic(capacity, refill);
    BucketConfiguration config = BucketConfiguration.builder().addLimit(limit).build();
    return Bucket.builder().addLimit(limit).build();
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain filterChain) throws ServletException, IOException {
    String apiKey = request.getHeader("X-API-KEY"); // per-key
    if (apiKey == null)
      apiKey = request.getRemoteAddr();
    Bucket tokenBucket = cache.computeIfAbsent(apiKey, k -> createBucket());
    if (tokenBucket.tryConsume(1)) {
      filterChain.doFilter(request, response);
    } else {
      response.setStatus(429);
      response.setContentType("application/json");
      response.getWriter().write("{\"error\":\"Too Many Requests\"}");
    }
  }
}
