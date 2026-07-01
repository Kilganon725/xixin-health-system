# 熙心健康体检系统 (xixin-health-system)

## 项目简介

**熙心健康体检系统** 是一个前后端分离的企业级 Web 体检预约与管理平台，面向体检机构的日常业务场景，覆盖从「用户预约」到「医生录入报告」的完整闭环。系统分为两个端：

- **普通用户端**：注册登录、医院浏览、体检套餐选择、预约日历、订单管理、体检报告查看。
- **医生端**：登录、订单管理、体检报告录入与归档。

本项目为课程实训项目，仅供学习使用。

## 技术栈

| 层级 | 技术选型 |
|------|----------|
| 后端 | JDK 17、Spring Boot 3.2.5、Spring MVC、MyBatis 3.0.3、MySQL、Lombok、Bean Validation |
| 前端 | Vue 3、Vite 5、Vue Router 4、Element Plus、Axios |
| 数据库 | MySQL（数据库名 `tijian`） |

前端说明：使用 **JavaScript**（非 TypeScript），采用 **Composition API + `<script setup>`** 写法；**不使用 Pinia**，登录态基于 `sessionStorage` 管理。

## 项目结构

```text
xixin-health-system/
├── xixin-backend/      后端 Spring Boot 工程（Java / Maven）
│   ├── src/main/java/com/xixin/health
│   │   ├── common       统一响应封装
│   │   ├── config       跨域等配置
│   │   ├── controller   API 控制器
│   │   ├── dto          请求 / 响应 DTO
│   │   ├── exception    业务异常与全局异常处理
│   │   ├── mapper       MyBatis Mapper 接口
│   │   ├── po           数据库实体
│   │   └── service      Service 接口与实现
│   ├── src/main/resources
│   │   ├── application.yml
│   │   └── mapper       MyBatis XML
│   ├── pom.xml
│   └── README_BACKEND.md
├── xixin-frontend/     前端 Vue 3 工程（Vite）
│   ├── src
│   │   ├── api          Axios 接口封装
│   │   ├── assets       图片与全局样式
│   │   ├── components   公共组件
│   │   ├── layouts      用户端 / 医生端布局
│   │   ├── router       路由配置
│   │   ├── utils        鉴权 / 格式化等工具
│   │   └── views        页面视图（common / user / doctor）
│   ├── index.html
│   ├── vite.config.js
│   └── package.json
├── database/
│   └── 熙康体检数据库.sql
├── docs/               课程文档目录
└── README.md
```

## 功能模块

### 普通用户端

- **注册登录**：手机号 + 密码注册与登录，登录态保存在 `sessionStorage`。
- **医院浏览**：查看医院列表与医院详情。
- **套餐选择**：按类型浏览体检套餐，查看套餐明细。
- **预约日历**：按医院与年月查询可预约日期与预约情况。
- **订单管理**：创建预约、查看我的订单列表与订单详情、取消预约。
- **体检报告查看**：查看个人已完成的体检报告及各项指标。

### 医生端

- **登录**：医生账号（`docCode`）+ 密码登录。
- **订单管理**：按状态与关键字查询订单。
- **体检报告录入与归档**：初始化报告、批量录入检查项明细、填写总体结论并完成归档。

## 主要后端接口清单

> 摘录自 `xixin-backend/README_BACKEND.md`，接口统一以 `/api` 为前缀。

**健康检查**
- `GET /api/health`

**用户 Users**
- `POST /api/users/login`
- `GET /api/users/exists/{userId}`
- `POST /api/users/register`
- `GET /api/users/{userId}`

**医生 Doctors**
- `POST /api/doctors/login`
- `GET /api/doctors/orders?state=1&keyword=汪`

**医院 Hospitals**
- `GET /api/hospitals?state=1`
- `GET /api/hospitals/{hpId}`

**套餐 Setmeals**
- `GET /api/setmeals?type=1`
- `GET /api/setmeals/{smId}`

**预约日历 Calendar**
- `GET /api/calendar?hpId=1&year=2026&month=7`

**订单 Orders**
- `POST /api/orders`
- `GET /api/orders?userId=12345672222&state=1`
- `GET /api/orders/{orderId}`
- `DELETE /api/orders/{orderId}?userId=12345672222`

**体检报告 Reports**
- `POST /api/reports/orders/{orderId}/initialize`
- `GET /api/reports/orders/{orderId}`
- `PUT /api/reports/orders/{orderId}/details`
- `POST /api/reports/orders/{orderId}/complete`
- `GET /api/reports/users/{userId}`

## 快速开始

### 1. 初始化数据库

```bash
mysql -u root -p < database/熙康体检数据库.sql
```

导入后会创建名为 `tijian` 的数据库。

### 2. 启动后端

```bash
cd xixin-backend
# 需在 src/main/resources/application.yml 中配置你本机的 MySQL 数据库密码
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080`。

### 3. 启动前端

```bash
cd xixin-frontend
npm install
npm run dev
```

前端默认运行在 `http://localhost:5173`，Vite 已配置将 `/api` 代理到后端 `http://localhost:8080`。

## 测试账号

| 角色 | 账号 | 密码 |
|------|------|------|
| 普通用户 | 手机号 `12345672222` | `123` |
| 医生 | 账号 `zzj` | `123` |

## 说明

本项目为课程实训项目（企业级 Web 开发项目实战 · Spring Boot），仅供学习与教学使用。
