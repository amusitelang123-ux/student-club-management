-- ============================================
-- 学生社团管理系统 - 数据库初始化脚本
-- ============================================

CREATE DATABASE IF NOT EXISTS student_club
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE student_club;

-- ============================================
-- 管理员表
-- ============================================
CREATE TABLE IF NOT EXISTS admin (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    name        VARCHAR(100),
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 学生表
-- ============================================
CREATE TABLE IF NOT EXISTS student (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_no  VARCHAR(50)  NOT NULL UNIQUE,
    name        VARCHAR(100) NOT NULL,
    password    VARCHAR(255) NOT NULL,
    gender      VARCHAR(10),
    phone       VARCHAR(20),
    email       VARCHAR(100),
    class_name  VARCHAR(100),
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 社团表
-- ============================================
CREATE TABLE IF NOT EXISTS club (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    club_no     VARCHAR(50)  NOT NULL UNIQUE,
    name        VARCHAR(100) NOT NULL,
    description TEXT,
    founder     VARCHAR(100),
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 成员表（外键关联学生表和社团表）
-- ============================================
CREATE TABLE IF NOT EXISTS member (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id  BIGINT       NOT NULL,
    club_id     BIGINT       NOT NULL,
    role        VARCHAR(50)  DEFAULT 'member',
    join_date   DATE,
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_member_student FOREIGN KEY (student_id) REFERENCES student(id),
    CONSTRAINT fk_member_club    FOREIGN KEY (club_id)    REFERENCES club(id),
    UNIQUE KEY uk_student_club (student_id, club_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 学生历史表（存储被删除的学生记录）
-- ============================================
CREATE TABLE IF NOT EXISTS student_history (
    id                   BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id           BIGINT       NOT NULL,
    student_no           VARCHAR(50),
    name                 VARCHAR(100),
    password             VARCHAR(255),
    gender               VARCHAR(10),
    phone                VARCHAR(20),
    email                VARCHAR(100),
    class_name           VARCHAR(100),
    original_create_time DATETIME,
    original_update_time DATETIME,
    deleted_at           DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_by           VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 社团历史表（存储被删除的社团记录）
-- ============================================
CREATE TABLE IF NOT EXISTS club_history (
    id                   BIGINT AUTO_INCREMENT PRIMARY KEY,
    club_id              BIGINT       NOT NULL,
    club_no              VARCHAR(50),
    name                 VARCHAR(100),
    description          TEXT,
    founder              VARCHAR(100),
    original_create_time DATETIME,
    original_update_time DATETIME,
    deleted_at           DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_by           VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 成员历史表（存储被删除的成员记录）
-- ============================================
CREATE TABLE IF NOT EXISTS member_history (
    id                   BIGINT AUTO_INCREMENT PRIMARY KEY,
    member_id            BIGINT       NOT NULL,
    student_id           BIGINT,
    club_id              BIGINT,
    role                 VARCHAR(50),
    join_date            DATE,
    original_create_time DATETIME,
    original_update_time DATETIME,
    deleted_at           DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_by           VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- 初始数据：默认管理员 admin / admin123
-- ============================================
INSERT INTO admin (username, password, name) VALUES ('admin', 'admin123', '系统管理员');
