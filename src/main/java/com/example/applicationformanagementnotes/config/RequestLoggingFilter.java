package com.example.applicationformanagementnotes.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) {
        long start = System.currentTimeMillis();
        try {
            chain.doFilter(req, res);
        } catch (Exception e) {
            log.error("request_failed method={} uri={} msg={}", req.getMethod(), req.getRequestURI(), e.getMessage());
            throw new RuntimeException(e);
        } finally {
            long ms = System.currentTimeMillis() - start;
            log.info("http_request method={} uri={} status={} durationMs={}",
                    req.getMethod(), req.getRequestURI(), res.getStatus(), ms);
        }
    }
}
