package com.raki.url_shortener.repo;


import aj.org.objectweb.asm.commons.Remapper;
import com.raki.url_shortener.model.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlMapping,Long> {
     Optional<UrlMapping> findByShortUrl(String shortUrl);
}
