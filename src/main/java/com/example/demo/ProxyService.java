package com.example.demo;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Enumeration;

@Service
public class ProxyService {

    private String targetUrl = "";

    public void setTargetUrl(String url) {
        this.targetUrl = url;
    }

    public ResponseEntity<byte[]> forwardRequest(HttpServletRequest request, byte[] body) {

        if (targetUrl == null || targetUrl.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("Target URL not set".getBytes());
        }

        RestTemplate restTemplate = new RestTemplate();

        // ✅ Build correct URL
        String path = request.getRequestURI().replace("/api", "");
        String url = targetUrl + path;

        // 🔥 Debug (very important)
        System.out.println("Forwarding request to: " + url);

        HttpHeaders headers = new HttpHeaders();

        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String key = headerNames.nextElement();
            headers.add(key, request.getHeader(key));
        }

        HttpMethod method = HttpMethod.valueOf(request.getMethod());

        HttpEntity<byte[]> entity = new HttpEntity<>(body, headers);

        return restTemplate.exchange(url, method, entity, byte[].class);
    }
}