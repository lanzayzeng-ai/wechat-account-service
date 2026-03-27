package com.example.zhihu.service;

import com.example.zhihu.entity.CrawlTaskLog;

public interface CrawlService {
    CrawlTaskLog crawlHotArticles(String triggerType);
}
