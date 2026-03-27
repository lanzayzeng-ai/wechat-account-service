package com.example.zhihu.controller;

import com.example.zhihu.dto.ArticleQueryRequest;
import com.example.zhihu.dto.SystemConfigRequest;
import com.example.zhihu.entity.Article;
import com.example.zhihu.entity.CrawlTaskLog;
import com.example.zhihu.entity.SystemConfig;
import com.example.zhihu.repository.ArticleRepository;
import com.example.zhihu.repository.CrawlTaskLogRepository;
import com.example.zhihu.repository.SystemConfigRepository;
import com.example.zhihu.service.CrawlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final ArticleRepository articleRepository;
    private final CrawlTaskLogRepository logRepository;
    private final SystemConfigRepository configRepository;
    private final CrawlService crawlService;

    @PostMapping("/articles/query")
    public Page<Article> query(@RequestBody ArticleQueryRequest req) {
        Sort sort = Sort.by("asc".equalsIgnoreCase(req.getDirection()) ? Sort.Direction.ASC : Sort.Direction.DESC, req.getSortBy());
        if (req.getStatus() == null || req.getStatus().isBlank()) {
            return articleRepository.findByTitleContainingIgnoreCase(req.getKeyword(), PageRequest.of(req.getPage() - 1, req.getSize(), sort));
        }
        return articleRepository.findByStatusAndTitleContainingIgnoreCase(req.getStatus(), req.getKeyword(), PageRequest.of(req.getPage() - 1, req.getSize(), sort));
    }

    @PutMapping("/articles/{id}/status")
    @CacheEvict(value = {"publicArticles", "publicArticleDetail"}, allEntries = true)
    public Article updateStatus(@PathVariable Long id, @RequestParam String status) {
        Article article = articleRepository.findById(id).orElseThrow();
        article.setStatus(status);
        return articleRepository.save(article);
    }

    @PostMapping("/crawl/run")
    public CrawlTaskLog runCrawl() {
        return crawlService.crawlHotArticles("MANUAL");
    }

    @GetMapping("/crawl/logs")
    public List<CrawlTaskLog> logs() {
        return logRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    @GetMapping("/configs")
    public Map<String, String> configs() {
        Map<String, String> map = new HashMap<>();
        configRepository.findAll().forEach(c -> map.put(c.getConfigKey(), c.getConfigValue()));
        return map;
    }

    @PutMapping("/configs")
    public List<SystemConfig> updateConfigs(@RequestBody @Valid SystemConfigRequest req) {
        upsert("crawler.cron", req.getCron(), "每日爬虫 cron 表达式");
        upsert("crawler.count", String.valueOf(req.getCrawlCount()), "每次爬取数量");
        return configRepository.findAll();
    }

    private void upsert(String key, String val, String desc) {
        SystemConfig config = configRepository.findByConfigKey(key).orElseGet(SystemConfig::new);
        config.setConfigKey(key);
        config.setConfigValue(val);
        config.setDescription(desc);
        configRepository.save(config);
    }
}
