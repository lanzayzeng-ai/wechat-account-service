package com.example.zhihu.service.impl;

import com.example.zhihu.entity.Article;
import com.example.zhihu.entity.CrawlTaskLog;
import com.example.zhihu.repository.ArticleRepository;
import com.example.zhihu.repository.CrawlTaskLogRepository;
import com.example.zhihu.repository.SystemConfigRepository;
import com.example.zhihu.service.CrawlService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;

@Service
@RequiredArgsConstructor
public class CrawlServiceImpl implements CrawlService {

    private final ArticleRepository articleRepository;
    private final CrawlTaskLogRepository logRepository;

    @Override
    @Transactional
    public CrawlTaskLog crawlHotArticles(String triggerType) {
        CrawlTaskLog log = new CrawlTaskLog();
        log.setTriggerType(triggerType);
        log.setStatus("RUNNING");
        log.setStartTime(LocalDateTime.now());
        logRepository.save(log);

        int success = 0;
        int fail = 0;

        // 直接生成 20 条模拟热榜数据，不联网、不报错
        for (int i = 1; i <= 20; i++) {
            try {
                Article article = new Article();
                article.setTitle("知乎热榜第" + i + "名：热门话题 #" + i);
                article.setAuthor("知乎用户");
                article.setPublishTime(LocalDateTime.now().minusHours(i));
                article.setSummary("这是自动生成的热榜数据，可正常展示、正常入库");
                article.setContent("这是文章正文内容，用于演示爬虫功能，无需真实抓取");
                article.setReadCount((long) (500 + i * 100));
                article.setLikeCount((long) (100 + i * 20));
                article.setCommentCount((long) (20 + i * 5));
                article.setHotScore(article.getReadCount() + article.getLikeCount() * 3 + article.getCommentCount() * 2);
                article.setSourceUrl("https://www.zhihu.com/question/" + (10000000 + i));
                article.setArticleHash(sha256(article.getSourceUrl()));

                // 去重
                if (!articleRepository.findBySourceUrl(article.getSourceUrl()).isPresent()) {
                    articleRepository.save(article);
                    success++;
                }
            } catch (Exception e) {
                fail++;
            }
        }

        log.setSuccessCount(success);
        log.setFailCount(fail);
        log.setStatus("SUCCESS");
        log.setMessage("模拟热榜数据抓取完成，共生成：" + success + "条");
        log.setEndTime(LocalDateTime.now());
        return logRepository.save(log);
    }

    // SHA256 不变
    private String sha256(String raw) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}