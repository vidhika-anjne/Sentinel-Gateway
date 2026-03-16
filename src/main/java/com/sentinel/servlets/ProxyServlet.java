package com.sentinel.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;

public class ProxyServlet extends HttpServlet {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private List<String> allowedDomains;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        // Read the "allowed-domains" parameter from web.xml or web-fragment.xml
        String domains = config.getInitParameter("allowed-domains");
        if (domains != null) {
            allowedDomains = Arrays.asList(domains.split(","));
        }
        System.out.println("Sentinel Proxy initialized with allowed domains: " + allowedDomains);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String targetUrl = request.getParameter("target");

        // VALIDATION LOGIC
        if (targetUrl == null || !isAllowed(targetUrl)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "This domain is not allowed by Sentinel Gateway.");
            return;
        }

        try {
            HttpRequest proxyRequest = HttpRequest.newBuilder().uri(URI.create(targetUrl)).build();
            HttpResponse<String> proxyResponse = httpClient.send(proxyRequest, HttpResponse.BodyHandlers.ofString());
            
            response.setContentType(proxyResponse.headers().firstValue("Content-Type").orElse("text/html"));
            response.getWriter().write(proxyResponse.body());
        } catch (Exception e) {
            response.sendError(500, "Proxy Error: " + e.getMessage());
        }
    }

    private boolean isAllowed(String url) {
        if (allowedDomains == null) return true; // If no list, allow all (default)
        return allowedDomains.stream().anyMatch(url::contains);
    }
}