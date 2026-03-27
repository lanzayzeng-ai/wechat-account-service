package com.example.zhihu.config;

import com.example.zhihu.repository.SystemConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("systemConfigProvider")
@RequiredArgsConstructor
public class SystemConfigProvider {
    private final SystemConfigRepository repository;

    @Value("${crawler.cron:0 0 8 * * ?}")
    private String fallbackCron;

    public String currentCron() {
        return repository.findByConfigKey("crawler.cron")
                .map(c -> c.getConfigValue())
                .orElse(fallbackCron);
    }
}
