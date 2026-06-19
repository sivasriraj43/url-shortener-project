package com.urlshortener.url_shortener.controller;

import com.urlshortener.url_shortener.entity.Url;
import com.urlshortener.url_shortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<Url> shortenUrl(@RequestBody Map<String, String> request) {

        Url url = urlService.createShortUrl(
                request.get("originalUrl"),
                request.get("customSlug")
        );

        return ResponseEntity.ok(url);
    }

    @GetMapping("/{slug}")
    public void redirect(@PathVariable String slug,
                         HttpServletResponse response) throws IOException {

        Url url = urlService.getUrlBySlug(slug);
        response.sendRedirect(url.getOriginalUrl());
    }
}