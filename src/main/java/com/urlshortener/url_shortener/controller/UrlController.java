package com.urlshortener.url_shortener.controller;

import com.urlshortener.url_shortener.entity.Url;
import com.urlshortener.url_shortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import com.urlshortener.url_shortener.entity.ClickEvent;
import com.urlshortener.url_shortener.repository.ClickEventRepository;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrlController {

    @Autowired
    private UrlService urlService;

    @Autowired
    private ClickEventRepository clickEventRepository;

    @PostMapping("/shorten")
    public ResponseEntity<Url> shortenUrl(@RequestBody Map<String, String> request) {

        Url url = urlService.createShortUrl(
                request.get("originalUrl"),
                request.get("customSlug")
        );

        return ResponseEntity.ok(url);
    }

    @GetMapping("/{slug}")
    public ResponseEntity<Void> redirect(
            @PathVariable String slug,
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        Url url = urlService.getUrlBySlug(slug);

        ClickEvent event = new ClickEvent();

        event.setUrlId(url.getId());
        event.setClickedAt(LocalDateTime.now());
        event.setIpAddress(request.getRemoteAddr());
        event.setUserAgent(
                request.getHeader("User-Agent"));

        clickEventRepository.save(event);

        response.sendRedirect(
                url.getOriginalUrl());

        return ResponseEntity
                .status(HttpStatus.FOUND)
                .build();
    }
}