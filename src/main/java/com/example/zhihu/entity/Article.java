package com.example.zhihu.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "article", indexes = {
        @Index(name = "idx_article_status_publish", columnList = "status,publish_time"),
        @Index(name = "idx_article_hot_score", columnList = "hot_score"),
        @Index(name = "idx_article_author", columnList = "author")
})
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 300)
    private String title;

    @Column(nullable = false, length = 120)
    private String author;

    @Column(name = "publish_time")
    private LocalDateTime publishTime;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Column(columnDefinition = "LONGTEXT")
    private String content;

    @Column(name = "read_count")
    private Long readCount = 0L;

    @Column(name = "like_count")
    private Long likeCount = 0L;

    @Column(name = "comment_count")
    private Long commentCount = 0L;

    @Column(name = "hot_score")
    private Long hotScore = 0L;

    @Column(name = "source_url", nullable = false, length = 500, unique = true)
    private String sourceUrl;

    @Column(name = "article_hash", nullable = false, length = 64, unique = true)
    private String articleHash;

    @Column(nullable = false, length = 20)
    private String status = "ONLINE";

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
