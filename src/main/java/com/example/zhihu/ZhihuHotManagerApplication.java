package com.example.zhihu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableCaching
@EnableScheduling
@SpringBootApplication
public class ZhihuHotManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhihuHotManagerApplication.class, args);
    }
}
