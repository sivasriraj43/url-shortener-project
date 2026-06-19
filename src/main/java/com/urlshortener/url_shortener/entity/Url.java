package com.urlshortener.url_shortener.entity;
import lombok.Data;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Data
@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String originalUrl;

    @Column(unique = true)
    private String shortSlug;

    private LocalDateTime createdAt;

    private LocalDateTime expiryDate;

    public Url() {}

    public Url(String originalUrl, String shortSlug, LocalDateTime createdAt, LocalDateTime expiryDate) {
        this.originalUrl = originalUrl;
        this.shortSlug = shortSlug;
        this.createdAt = createdAt;
        this.expiryDate = expiryDate;
    }

    // getters and setters
}