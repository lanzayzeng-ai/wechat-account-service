CREATE DATABASE IF NOT EXISTS zhihu_hot DEFAULT CHARACTER SET utf8mb4;
USE zhihu_hot;

CREATE TABLE IF NOT EXISTS article (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(300) NOT NULL,
  author VARCHAR(120) NOT NULL,
  publish_time DATETIME NULL,
  summary TEXT NULL,
  content LONGTEXT NULL,
  read_count BIGINT DEFAULT 0,
  like_count BIGINT DEFAULT 0,
  comment_count BIGINT DEFAULT 0,
  hot_score BIGINT DEFAULT 0,
  source_url VARCHAR(500) NOT NULL UNIQUE,
  article_hash VARCHAR(64) NOT NULL UNIQUE,
  status VARCHAR(20) NOT NULL DEFAULT 'ONLINE',
  created_at DATETIME NOT NULL,
  updated_at DATETIME NOT NULL,
  INDEX idx_article_status_publish (status, publish_time),
  INDEX idx_article_hot_score (hot_score),
  INDEX idx_article_author (author)
);

CREATE TABLE IF NOT EXISTS crawl_task_log (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  trigger_type VARCHAR(20) NOT NULL,
  start_time DATETIME NOT NULL,
  end_time DATETIME NULL,
  status VARCHAR(20) NOT NULL,
  success_count INT NOT NULL DEFAULT 0,
  fail_count INT NOT NULL DEFAULT 0,
  message TEXT NULL,
  INDEX idx_task_start_time (start_time)
);

CREATE TABLE IF NOT EXISTS system_config (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  config_key VARCHAR(60) NOT NULL UNIQUE,
  config_value VARCHAR(500) NOT NULL,
  description VARCHAR(255) NULL
);

INSERT INTO system_config(config_key, config_value, description)
VALUES ('crawler.cron', '0 0 8 * * ?', '每日爬虫 cron 表达式')
ON DUPLICATE KEY UPDATE config_value = VALUES(config_value);

INSERT INTO system_config(config_key, config_value, description)
VALUES ('crawler.count', '20', '每次爬取数量')
ON DUPLICATE KEY UPDATE config_value = VALUES(config_value);
