package com.urlshortener.url_shortener.repository;

import com.urlshortener.url_shortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Optional<Url> findByShortSlug(String slug);
}