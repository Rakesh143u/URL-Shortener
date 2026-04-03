package com.raki.url_shortener.service;


import com.raki.url_shortener.model.UrlMapping;
import com.raki.url_shortener.repo.UrlRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UrlService {

    private UrlRepository repo;
    public UrlService(UrlRepository repo){
        this.repo=repo;
    }
    public String shortenUrl(String url,String customUrl) {
        String shortCode = new String(customUrl);
        UrlMapping mapping = new UrlMapping();
        mapping.setOriginalUrl(url);
        mapping.setShortUrl(shortCode);
        mapping.setCreatedAt(LocalDateTime.now());
        mapping.setExpiresAt(LocalDateTime.now().plusDays(7));
        mapping.setClickCount(0L);
        repo.save(mapping);
        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {
       UrlMapping mapping = repo.findByShortUrl(shortCode).orElseThrow(()->new RuntimeException("URL Not found"));
       if(mapping.getExpiresAt()!=null&&mapping.getExpiresAt().isBefore(LocalDateTime.now())){
           throw new RuntimeException("URL Expired");
       }
       mapping.setClickCount(mapping.getClickCount()+1);
       mapping.setLastAccessedAt(LocalDateTime.now());
       repo.save(mapping);
       return mapping.getOriginalUrl();
    }
}
