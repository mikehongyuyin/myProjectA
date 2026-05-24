-- db-init.sql：请使用具有足够权限的 MySQL 用户（如 root）执行此脚本
CREATE DATABASE IF NOT EXISTS demo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE demo_db;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100)
);

INSERT INTO users (name, email) VALUES ('Alice','alice@example.com'), ('Bob','bob@example.com');

-- 创建并授权用户 101（如果尚未创建）
CREATE USER IF NOT EXISTS `101`@`localhost` IDENTIFIED BY '123456';
GRANT ALL PRIVILEGES ON demo_db.* TO `101`@`localhost`;
FLUSH PRIVILEGES;
