package com.sentinel.filters;

import com.sentinel.utils.SentinelResponseWrapper;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

public class ContentTransformerFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        SentinelResponseWrapper wrapper = new SentinelResponseWrapper((HttpServletResponse) response);

        // 1. Let the request finish
        chain.doFilter(request, wrapper);

        // 2. Get the captured HTML
        byte[] content = wrapper.getCapture();
        String html = new String(content, "UTF-8");

        // 3. Transformation: Masking (Example: Hide emails)
        // Replaces something@email.com with [MASKED]
        String maskedHtml = html.replaceAll("[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+", "[PROTECTED]");

        // 4. Optimization: GZIP Compression
        HttpServletResponse originalResponse = (HttpServletResponse) response;
        originalResponse.setHeader("Content-Encoding", "gzip");
        
        GZIPOutputStream gzipStream = new GZIPOutputStream(originalResponse.getOutputStream());
        gzipStream.write(maskedHtml.getBytes("UTF-8"));
        gzipStream.close();
    }
}