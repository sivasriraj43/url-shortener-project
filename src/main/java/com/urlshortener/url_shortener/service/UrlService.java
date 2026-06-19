package com.urlshortener.url_shortener.service;

import com.urlshortener.url_shortener.entity.Url;
import com.urlshortener.url_shortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    public Url createShortUrl(String originalUrl, String customSlug) {

        String slug = (customSlug != null && !customSlug.isEmpty())
                ? customSlug
                : UUID.randomUUID().toString().substring(0, 6);

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortSlug(slug);
        url.setCreatedAt(LocalDateTime.now());

        return urlRepository.save(url);
    }

    public Url getUrlBySlug(String slug) {
        return urlRepository.findByShortSlug(slug)
                .orElseThrow(() -> new RuntimeException("Slug not found"));
    }
}