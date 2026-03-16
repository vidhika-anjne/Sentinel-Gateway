package com.sentinel.utils;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintWriter;

public class SentinelResponseWrapper extends HttpServletResponseWrapper {
    private final ByteArrayOutputStream capture = new ByteArrayOutputStream();
    private ServletOutputStream output;
    private PrintWriter writer;

    public SentinelResponseWrapper(HttpServletResponse response) {
        super(response);
    }

    @Override
    public ServletOutputStream getOutputStream() {
        if (output == null) {
            output = new ServletOutputStream() {
                @Override public boolean isReady() { return true; }
                @Override public void setWriteListener(WriteListener wl) {}
                @Override public void write(int b) { capture.write(b); }
            };
        }
        return output;
    }

    @Override
    public PrintWriter getWriter() {
        if (writer == null) writer = new PrintWriter(capture);
        return writer;
    }

    public byte[] getCapture() {
        if (writer != null) writer.flush();
        return capture.toByteArray();
    }
}