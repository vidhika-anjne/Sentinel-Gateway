package com.sentinel.utils;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

public class GatewayLifecycleListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Calculate memory in MB
        long maxMemory = Runtime.getRuntime().maxMemory() / (1024 * 1024);
        
        System.out.println("==========================================");
        System.out.println("   SENTINEL GATEWAY: ACTIVATED           ");
        System.out.println("   Status: Healthy                       ");
        System.out.println("   Allocated Memory: " + maxMemory + "MB ");
        System.out.println("   Ready to intercept and protect.       ");
        System.out.println("==========================================");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Sentinel Gateway: Shutting down gracefully.");
    }
}