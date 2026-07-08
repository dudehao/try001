CREATE DATABASE IF NOT EXISTS library_management DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE library_management;

-- 管理员表
CREATE TABLE IF NOT EXISTS admin (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    admin_number VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(50),
    password VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 借阅人表
CREATE TABLE IF NOT EXISTS borrower (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    borrower_number VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(50),
    apply_type VARCHAR(50),
    deposit DOUBLE,
    borrow_limit INT,
    contact_info VARCHAR(100),
    apply_time DATETIME,
    status VARCHAR(20)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 图书表
CREATE TABLE IF NOT EXISTS book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_number VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100),
    description TEXT,
    category VARCHAR(50),
    status VARCHAR(20),
    borrower_id BIGINT,
    borrow_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 借阅记录表
CREATE TABLE IF NOT EXISTS borrow_record (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT,
    borrower_id BIGINT,
    borrow_time DATETIME,
    return_time DATETIME,
    due_time DATETIME,
    status VARCHAR(20),
    FOREIGN KEY (book_id) REFERENCES book(id),
    FOREIGN KEY (borrower_id) REFERENCES borrower(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入默认管理员账号
INSERT INTO admin (admin_number, name, password) VALUES ('ADMIN001', '系统管理员', 'admin123');