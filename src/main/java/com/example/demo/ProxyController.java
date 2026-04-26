package com.example.demo;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
public class ProxyController {

    @Autowired
    private ProxyService proxyService;

    // ✅ Set target URL
    @GetMapping("/set-target")
    public String setTarget(@RequestParam String url) {
        proxyService.setTargetUrl(url);
        return "Target URL set to: " + url;
    }

    // ✅ Proxy only API calls
    @RequestMapping("/api/**")
    public ResponseEntity<byte[]> proxy(
            HttpServletRequest request,
            @RequestBody(required = false) byte[] body
    ) throws IOException {

        return proxyService.forwardRequest(request, body);
    }
}