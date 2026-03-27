package com.example.zhihu.config;

import com.example.zhihu.entity.SystemConfig;
import com.example.zhihu.repository.SystemConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StartupConfigInitializer implements CommandLineRunner {
    private final SystemConfigRepository repository;
    @Value("${crawler.cron:0 0 8 * * ?}")
    private String defaultCron;
    @Value("${crawler.count:20}")
    private Integer defaultCount;

    @Override
    public void run(String... args) {
        saveIfAbsent("crawler.cron", defaultCron, "每日爬虫 cron 表达式");
        saveIfAbsent("crawler.count", String.valueOf(defaultCount), "每次爬取数量");
    }

    private void saveIfAbsent(String key, String val, String desc) {
        if (repository.findByConfigKey(key).isEmpty()) {
            SystemConfig config = new SystemConfig();
            config.setConfigKey(key);
            config.setConfigValue(val);
            config.setDescription(desc);
            repository.save(config);
        }
    }
}
