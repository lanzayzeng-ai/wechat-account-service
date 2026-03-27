package com.example.zhihu.repository;

import com.example.zhihu.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Optional<Article> findBySourceUrl(String sourceUrl);

    Optional<Article> findByArticleHash(String articleHash);

    Page<Article> findByStatusAndTitleContainingIgnoreCase(String status, String keyword, Pageable pageable);

    Page<Article> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
}
