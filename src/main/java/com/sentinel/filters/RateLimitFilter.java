package com.sentinel.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class RateLimitFilter implements Filter {

    // Map to store: Key = IP Address, Value = Number of requests
    private final Map<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
    private int maxRequestsPerMinute;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Read the limit from John's configuration
        String limit = filterConfig.getInitParameter("max-requests");
        this.maxRequestsPerMinute = (limit != null) ? Integer.parseInt(limit) : 100; // Default 100
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        String clientIp = req.getRemoteAddr(); // Identify the user by IP

        // Increase count for this IP
        requestCounts.putIfAbsent(clientIp, new AtomicInteger(0));
        int count = requestCounts.get(clientIp).incrementAndGet();

        if (count > maxRequestsPerMinute) {
            res.setStatus(429); // 429 = Too Many Requests
            res.getWriter().write("Sentinel Gateway: Rate Limit Exceeded. Slow down!");
            return; // STOP the request here. Don't call chain.doFilter()
        }

        // Allow the request to proceed
        chain.doFilter(request, response);
    }
}