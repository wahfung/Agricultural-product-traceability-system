# 农产品溯源系统

## 技术栈

- 后端: SpringBoot 2.7 + MyBatis-Plus + Spring Security + JWT
- 前端: Vue 3 + Element Plus + Vue Router 4 + Pinia + Axios
- 数据库: MySQL 8.0
- 构建: Maven (后端) + Vite (前端)

## 本地启动

### 1. 启动 MySQL 8.0

创建数据库和账号，并导入初始化脚本:

```bash
mysql -uroot -p < db/init.sql
```

默认连接配置:

- 数据库: trace_db
- 用户名: trace_user
- 密码: trace_pass
- 主机: localhost
- 端口: 3306

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端接口默认监听:

- http://localhost:8080

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端页面默认访问:

- http://localhost:5173/login

如需生产构建:

```bash
cd frontend
npm run build
```

## 单容器部署

项目根目录外部提供独立 Dockerfile，可构建同时运行前端 nginx 和后端 Spring Boot 的应用镜像。数据库使用独立 MySQL 8.0 容器，并与应用容器加入同一个 Docker 网络。

访问地址:

- 前端页面: http://localhost/login
- 后端接口: http://localhost/api

## 测试账号

| 用户名 | 密码 | 角色 | 说明 |
|--------|------|------|------|
| admin | 123456 | ADMIN | 系统管理员，拥有全部权限 |
| farmer | 123456 | FARMER | 农户，可管理自己的商品 |
| logistics | 123456 | LOGISTICS | 物流管理员，可管理物流记录 |
| user | 123456 | USER | 普通用户，可查看热门产品和溯源查询 |

## 功能模块

### 公开功能
- 用户注册/登录
- 热门农产品展示（卡片分页）
- 溯源码查询（商品信息 + 物流轨迹）

### 农户中心（FARMER/ADMIN）
- 查看我的商品列表
- 添加新商品（自动生成溯源码）
- 删除商品

### 物流中心（LOGISTICS/ADMIN）
- 查看物流记录列表
- 添加物流记录
- 删除物流记录

### 后台管理（ADMIN）
- 用户管理（查看/删除）
- 商品管理（查看/删除）
- 物流管理（查看/删除）
