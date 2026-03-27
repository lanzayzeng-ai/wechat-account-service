package com.example.zhihu.repository;

import com.example.zhihu.entity.CrawlTaskLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CrawlTaskLogRepository extends JpaRepository<CrawlTaskLog, Long> {
}
