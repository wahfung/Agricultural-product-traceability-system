-- 农产品溯源系统数据库初始化
SET NAMES utf8mb4;
SET CHARACTER SET utf8mb4;

CREATE DATABASE IF NOT EXISTS trace_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE trace_db;

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role ENUM('USER','FARMER','LOGISTICS','ADMIN') NOT NULL DEFAULT 'USER',
    nickname VARCHAR(50),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 农产品表
CREATE TABLE IF NOT EXISTS product (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    category VARCHAR(50),
    origin VARCHAR(100),
    produce_date DATE,
    shelf_life VARCHAR(50),
    trace_code VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    is_hot TINYINT(1) NOT NULL DEFAULT 0,
    farmer_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (farmer_id) REFERENCES sys_user(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 物流表
CREATE TABLE IF NOT EXISTS logistics (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    trace_code VARCHAR(50) NOT NULL,
    company VARCHAR(100),
    status VARCHAR(50),
    location VARCHAR(200),
    description VARCHAR(500),
    operator_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (operator_id) REFERENCES sys_user(id),
    INDEX idx_trace_code (trace_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ========== 种子数据 ==========

-- 用户 (密码均为 123456 的 BCrypt 哈希)
INSERT INTO sys_user (username, password, role, nickname) VALUES
('admin',     '$2a$10$2ta0mrSU7ORg9SWaTw4OIOhfQeQZisPMIZVSJcxPjZExloDQSsXbG', 'ADMIN',     '系统管理员'),
('farmer',    '$2a$10$2ta0mrSU7ORg9SWaTw4OIOhfQeQZisPMIZVSJcxPjZExloDQSsXbG', 'FARMER',    '张农户'),
('logistics', '$2a$10$2ta0mrSU7ORg9SWaTw4OIOhfQeQZisPMIZVSJcxPjZExloDQSsXbG', 'LOGISTICS', '李物流'),
('user',      '$2a$10$2ta0mrSU7ORg9SWaTw4OIOhfQeQZisPMIZVSJcxPjZExloDQSsXbG', 'USER',      '王用户');

-- 农产品 (farmer_id=2 即 farmer 用户)
INSERT INTO product (name, category, origin, produce_date, shelf_life, trace_code, description, is_hot, farmer_id) VALUES
('有机苹果',   '水果', '山东烟台', '2025-10-01', '30天',  'TRACE20251001001', '烟台红富士有机苹果，自然成熟，口感脆甜',           1, 2),
('绿色蔬菜',   '蔬菜', '云南昆明', '2025-11-15', '7天',   'TRACE20251115002', '高原无公害绿色蔬菜，新鲜采摘',                   1, 2),
('生态大米',   '粮食', '黑龙江五常', '2025-09-20', '365天', 'TRACE20250920003', '五常稻花香生态大米，颗粒饱满',                   1, 2),
('土鸡蛋',     '禽蛋', '贵州遵义', '2025-12-01', '30天',  'TRACE20251201004', '散养土鸡蛋，营养丰富',                           1, 2),
('新鲜草莓',   '水果', '辽宁丹东', '2025-12-10', '5天',   'TRACE20251210005', '丹东九九草莓，香甜多汁',                         1, 2),
('有机茶叶',   '茶叶', '福建武夷山', '2025-08-15', '730天', 'TRACE20250815006', '武夷山大红袍有机茶叶',                           0, 2),
('散养黑猪肉', '肉类', '四川成都', '2025-12-05', '3天',   'TRACE20251205007', '散养黑猪肉，肉质鲜嫩',                           0, 2),
('高山蜂蜜',   '蜂产品', '云南香格里拉', '2025-07-20', '730天', 'TRACE20250720008', '高山野生蜂蜜，纯天然无添加',                 0, 2),
('有机核桃',   '坚果', '新疆阿克苏', '2025-10-10', '180天', 'TRACE20251010009', '薄皮核桃，果仁饱满',                             0, 2),
('富硒小米',   '粮食', '山西沁州', '2025-09-01', '365天', 'TRACE20250901010', '沁州黄小米，富含硒元素',                           0, 2);

-- 物流记录 (operator_id=3 即 logistics 用户)
INSERT INTO logistics (trace_code, company, status, location, description, operator_id) VALUES
('TRACE20251001001', '顺丰速运', '已发货', '山东烟台分拣中心', '商品已从产地发出',           3),
('TRACE20251001001', '顺丰速运', '运输中', '济南中转站',       '商品已到达济南中转站',       3),
('TRACE20251001001', '顺丰速运', '已送达', '北京朝阳区',       '商品已送达目的地',           3),
('TRACE20251115002', '京东物流', '已发货', '云南昆明仓库',     '蔬菜已冷链发出',             3),
('TRACE20251115002', '京东物流', '运输中', '成都中转仓',       '冷链运输中',                 3),
('TRACE20251210005', '中通快递', '已发货', '辽宁丹东产地',     '草莓已包装发出，冷链运输',   3);
