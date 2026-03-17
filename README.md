# Sentinel Gateway ???

**Sentinel Gateway** is a high-performance, modular API Gateway and Proxy server built with the **Jakarta Servlet API**. Designed for security, performance, and seamless traffic management, it provides a lightweight middleware layer to protect and monitor your web applications.

---

## ?? Key Features

*   **Transparent Reverse Proxy:** Forwards incoming requests to target URLs with domain validation and security whitelisting.
*   **Intelligent Throttling:** Built-in **Rate Limiter** using an IP-based request ceiling to prevent DDoS attacks and API abuse.
*   **On-the-fly Data Masking:** Automatically detects and masks sensitive information (like emails) in response bodies before they reach the client.
*   **Performance Optimization:** Transparent **GZIP Compression** for all proxied and transformed content to minimize bandwidth usage.
*   **Real-time Observability:** `GatewayLogger` and `GatewayLifecycleListener` provide detailed traffic logs and system health monitoring.
*   **Plug-and-Play Integration:** Includes `web-fragment.xml` for Jakarta containers and **Spring Boot Auto-Configuration** for modern Spring applications.

---

## ??? Architecture & Components

The gateway is built on a modular filter-based architecture:

*   **`ProxyServlet`**: The core forwarding engine. Handles dynamic proxying via `/gateway?target=URL`.
*   **`RateLimitFilter`**: Implements traffic control based on client IP.
*   **`ContentTransformerFilter`**: Intercepts and modifies response buffers using `SentinelResponseWrapper` for masking and compression.
*   **`GatewayLogger`**: Logs every request method, URI, and timestamp for auditing.
*   **`GatewayLifecycleListener`**: Tracks application startup, shutdown, and memory usage.

---

## ?? Tech Stack

- **Language:** Java 17
- **Specification:** Jakarta Servlet API 6.0
- **Framework Support:** Spring Boot 3.x (Auto-configuration included)
- **Build System:** Maven
- **Compatible Servers:** Tomcat 10.1+, Jetty 11+, GlassFish 7+

---

## ?? Getting Started

### Prerequisites
- JDK 17 or higher
- Apache Maven 3.8+

### Installation & Build
Clone the repository and build the project using Maven:
```bash
git clone https://github.com/your-username/sentinel-gateway.git
cd sentinel-gateway
mvn clean package
```

### Running Locally
You can run the gateway immediately using the included Maven Tomcat plugin:
```bash
mvn tomcat7:run

### Spring Boot Integration
To use Sentinel in a Spring Boot project, simply add it as a dependency. The `SentinelAutoConfiguration` will automatically:
- Register the `GatewayLogger` for all requests (`/*`).
- Register the `ProxyServlet` at the `/gateway/*` endpoint.

```
Once started:
- **Landing Page:** http://localhost:8080/
- **Proxy Endpoint:** http://localhost:8080/gateway?target=https://github.com

---

## ?? Configuration

Security and performance settings can be adjusted in src/main/resources/META-INF/web-fragment.xml or by passing parameters to the ProxyServlet:

| Parameter | Default Value | Description |
| :--- | :--- | :--- |
| allowed-domains | google.com, github.com | CSV of domains the proxy is allowed to fetch from. |
| max-requests | 100 | Max requests per minute per IP for the Rate Limiter. |
| enable-compression | true | Toggle GZIP compression for proxied content. |

---

## ?? License
This project is licensed under the MIT License - see the LICENSE file for details.
