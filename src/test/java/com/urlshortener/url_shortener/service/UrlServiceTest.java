package com.urlshortener.url_shortener.service;

import com.urlshortener.url_shortener.entity.Url;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UrlServiceTest {

    @Autowired
    private UrlService urlService;

    @Test
    void testShortenUrl() {

        Url url = urlService.createShortUrl(
                "https://example.com",
                null
        );

        assertNotNull(url);
        assertNotNull(url.getShortSlug());
        assertEquals(
                "https://example.com",
                url.getOriginalUrl()
        );
    }

    
}