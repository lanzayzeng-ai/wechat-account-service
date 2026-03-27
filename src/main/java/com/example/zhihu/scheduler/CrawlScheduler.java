package com.example.zhihu.scheduler;

import com.example.zhihu.service.CrawlService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CrawlScheduler {
    private final CrawlService crawlService;

    @Scheduled(cron = "#{@systemConfigProvider.currentCron()}")
    public void dailyCrawl() {
        crawlService.crawlHotArticles("SCHEDULED");
    }
}
