package com.urlshortener.url_shortener.repository;

import com.urlshortener.url_shortener.entity.ClickEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {

}