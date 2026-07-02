# 熙心健康体检系统 - 项目技术文档

## 目录

- [1. 项目概述](#1-项目概述)
- [2. 技术架构](#2-技术架构)
- [3. 数据库设计](#3-数据库设计)
- [4. 后端架构](#4-后端架构)
- [5. 前端架构](#5-前端架构)
- [6. API 接口文档](#6-api-接口文档)
- [7. 业务流程](#7-业务流程)
- [8. 部署指南](#8-部署指南)
- [9. 测试账号](#9-测试账号)

---

## 1. 项目概述

### 1.1 项目简介

**熙心健康体检系统** 是一个前后端分离的企业级 Web 体检预约与管理平台，面向体检机构的日常业务场景，覆盖从「用户预约」到「医生录入报告」的完整闭环。

### 1.2 系统功能

系统分为两个端：

| 端类型 | 功能模块 |
|--------|----------|
| 普通用户端 | 注册登录、医院浏览、体检套餐选择、预约日历、订单管理、体检报告查看 |
| 医生端 | 登录、订单管理、体检报告录入与归档 |

### 1.3 项目结构

```
xixin-health-system/
├── xixin-backend/          # 后端 Spring Boot 工程（Java / Maven）
│   ├── src/main/java/com/xixin/health
│   │   ├── common/         # 统一响应封装
│   │   ├── config/         # 跨域等配置
│   │   ├── controller/     # API 控制器
│   │   ├── dto/            # 请求 / 响应 DTO
│   │   ├── exception/      # 业务异常与全局异常处理
│   │   ├── mapper/         # MyBatis Mapper 接口
│   │   ├── po/             # 数据库实体
│   │   └── service/        # Service 接口与实现
│   ├── src/main/resources
│   │   ├── application.yml
│   │   └── mapper/         # MyBatis XML
│   ├── pom.xml
│   └── README_BACKEND.md
├── xixin-frontend/         # 前端 Vue 3 工程（Vite）
│   ├── src
│   │   ├── api/            # Axios 接口封装
│   │   ├── assets/         # 图片与全局样式
│   │   ├── components/     # 公共组件
│   │   ├── layouts/        # 用户端 / 医生端布局
│   │   ├── router/         # 路由配置
│   │   ├── utils/          # 鉴权 / 格式化等工具
│   │   └── views/          # 页面视图（common / user / doctor）
│   ├── index.html
│   ├── vite.config.js
│   └── package.json
├── database/
│   └── 熙康体检数据库.sql    # 数据库初始化脚本
├── docs/                   # 项目文档目录
└── README.md
```

---

## 2. 技术架构

### 2.1 技术栈总览

| 层级 | 技术选型 | 版本 |
|------|----------|------|
| 后端框架 | Spring Boot | 3.2.5 |
| 后端语言 | Java | 17 |
| ORM框架 | MyBatis | 3.0.3 |
| 数据库 | MySQL | 8.x |
| 前端框架 | Vue | 3.4.27 |
| 构建工具 | Vite | 5.2.11 |
| 路由 | Vue Router | 4.3.2 |
| UI组件库 | Element Plus | 2.7.4 |
| HTTP客户端 | Axios | 1.7.2 |

### 2.2 后端依赖

```xml
<!-- Spring Boot Web -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- 参数校验 -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-validation</artifactId>
</dependency>

<!-- MyBatis -->
<dependency>
    <groupId>org.mybatis.spring.boot</groupId>
    <artifactId>mybatis-spring-boot-starter</artifactId>
    <version>3.0.3</version>
</dependency>

<!-- MySQL 驱动 -->
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
</dependency>

<!-- Lombok -->
<dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
</dependency>
```

### 2.3 前端依赖

```json
{
  "dependencies": {
    "@element-plus/icons-vue": "^2.3.1",
    "axios": "^1.7.2",
    "element-plus": "^2.7.4",
    "vue": "^3.4.27",
    "vue-router": "^4.3.2"
  },
  "devDependencies": {
    "@vitejs/plugin-vue": "^5.0.4",
    "vite": "^5.2.11"
  }
}
```

### 2.4 架构特点

- **前后端分离**：前端通过 Vite 代理 `/api` 请求到后端
- **RESTful API**：统一的 API 设计风格
- **统一响应格式**：所有接口返回 `ApiResponse<T>` 格式
- **会话管理**：基于 `sessionStorage` 的登录态管理（无 Token/JWT）
- **不使用 Pinia**：状态直接存储在 `sessionStorage`

---

## 3. 数据库设计

### 3.1 数据库概述

- **数据库名称**：`tijian`
- **字符集**：UTF-8

### 3.2 数据表结构

#### 3.2.1 用户表 (users)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| userId | varchar(11) | PK | 用户编号（手机号码） |
| password | varchar(20) | NOT NULL | 密码 |
| realName | varchar(20) | NOT NULL | 真实姓名 |
| sex | int | NOT NULL | 性别（1：男；0：女） |
| identityCard | varchar(18) | NOT NULL | 身份证号 |
| birthday | date | NOT NULL | 出生日期 |
| userType | int | NOT NULL | 用户类型（1：普通用户；2：东软内部员工；3：其他） |

#### 3.2.2 医生表 (doctor)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| docId | int | PK | 医生编号 |
| docCode | varchar(20) | NOT NULL, UNIQUE | 医生编码 |
| realName | varchar(20) | NOT NULL | 真实姓名 |
| password | varchar(20) | NOT NULL | 密码 |
| sex | int | NOT NULL | 性别 |
| deptno | int | NOT NULL | 所属科室（1：检验科；2：内科；3：外科） |

#### 3.2.3 医院表 (hospital)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| hpId | int | PK, AUTO_INCREMENT | 医院编号 |
| name | varchar(30) | NOT NULL | 医院名称 |
| picture | mediumtext | NOT NULL | 医院图片 |
| telephone | varchar(20) | NOT NULL | 医院电话 |
| address | varchar(100) | NOT NULL | 医院地址 |
| businessHours | varchar(100) | NOT NULL | 营业时间 |
| deadline | varchar(30) | NOT NULL | 采血截止时间 |
| rule | varchar(30) | NOT NULL | 预约人数规则 |
| state | int | NOT NULL | 医院状态（1：正常；2：其他） |

#### 3.2.4 套餐表 (setmeal)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| smId | int | PK, AUTO_INCREMENT | 套餐编号 |
| name | varchar(255) | NOT NULL | 套餐名称 |
| type | int | NOT NULL | 套餐类型（1：男士套餐；0：女士套餐） |
| price | int | NOT NULL | 套餐价格 |

#### 3.2.5 套餐明细表 (setmealdetailed)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| sdId | int | PK | 套餐明细编号 |
| smId | int | NOT NULL | 套餐编号 |
| ciId | int | NOT NULL | 检查项编号 |

#### 3.2.6 检查项表 (checkitem)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| ciId | int | PK | 检查项编号 |
| ciName | varchar(30) | NOT NULL | 检查项名称 |
| ciContent | varchar(200) | NOT NULL | 检查项内容 |
| meaning | varchar(200) | - | 检查项意义 |
| remarks | varchar(50) | - | 备注 |

#### 3.2.7 检查项明细表 (checkitemdetail)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| cdId | int | PK | 检查项明细编号 |
| name | varchar(40) | NOT NULL | 检查项明细名称 |
| unit | varchar(20) | - | 检查项明细单位 |
| minrange | double | - | 正常值范围最小值 |
| maxrange | double | - | 正常值范围最大值 |
| normalValue | varchar(20) | - | 正常值（非数字型） |
| normalValueString | varchar(20) | - | 验证范围说明文字 |
| type | int | NOT NULL, DEFAULT 1 | 类型（1-5种类型） |
| ciId | int | NOT NULL | 所属检查项编号 |
| remarks | varchar(100) | - | 备注 |

**检查项明细类型说明：**
- 1：数值范围验证型
- 2：数值相等验证型
- 3：无需验证型
- 4：描述型
- 5：其它

#### 3.2.8 订单表 (orders)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| orderId | int | PK, AUTO_INCREMENT | 订单编号 |
| orderDate | date | NOT NULL | 预约日期 |
| userId | varchar(11) | NOT NULL | 客户编号 |
| hpId | int | NOT NULL | 所属医院编号 |
| smId | int | NOT NULL | 所属套餐编号 |
| state | int | NOT NULL, DEFAULT 1 | 订单状态（1：未归档；2：已归档） |

#### 3.2.9 检查项报告表 (cireport)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| cirId | int | PK, AUTO_INCREMENT | 检查项报告主键 |
| ciId | int | NOT NULL | 检查项编号 |
| ciName | varchar(30) | NOT NULL | 检查项名称 |
| orderId | int | NOT NULL | 所属订单编号 |

#### 3.2.10 检查项明细报告表 (cidetailedreport)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| cidrId | int | PK, AUTO_INCREMENT | 检查项明细报告主键 |
| name | varchar(40) | NOT NULL | 检查项明细名称 |
| unit | varchar(20) | - | 检查项明细单位 |
| minrange | double | - | 正常值范围最小值 |
| maxrange | double | - | 正常值范围最大值 |
| normalValue | varchar(20) | - | 正常值（非数字型） |
| normalValueString | varchar(20) | - | 验证范围说明文字 |
| type | int | NOT NULL, DEFAULT 1 | 检查项明细类型 |
| value | varchar(100) | - | 检查项目明细值 |
| isError | int | NOT NULL, DEFAULT 0 | 是否异常（0：无异常；1：异常） |
| ciId | int | NOT NULL | 所属检查项报告编号 |

#### 3.2.11 总检结论项表 (overallresult)

| 字段名 | 类型 | 约束 | 说明 |
|--------|------|------|------|
| orId | int | PK, AUTO_INCREMENT | 总检结论项编号 |
| title | varchar(40) | NOT NULL | 总检结论项标题 |
| content | varchar(400) | - | 总检结论项内容 |
| orderId | int | NOT NULL | 所属订单编号 |

### 3.3 数据库 ER 关系

```
users (1) ──────< orders (n)
                    │
hospital (1) ──────┤
                    │
setmeal (1) ───────┘
    │
    └───< setmealdetailed (n) >─── checkitem (1)
                                       │
                                       └───< checkitemdetail (n)

orders (1) ──────< cireport (n) ──────< cidetailedreport (n)
    │
    └───< overallresult (n)
```

---

## 4. 后端架构

### 4.1 分层架构

```
┌─────────────────────────────────────────────────┐
│                   Controller                     │  ← 接收请求，参数校验
├─────────────────────────────────────────────────┤
│                    Service                       │  ← 业务逻辑处理
├─────────────────────────────────────────────────┤
│                    Mapper                        │  ← 数据访问层（MyBatis）
├─────────────────────────────────────────────────┤
│                   Database                       │  ← MySQL
└─────────────────────────────────────────────────┘
```

### 4.2 包结构说明

| 包名 | 说明 | 主要类 |
|------|------|--------|
| common | 统一响应封装 | ApiResponse |
| config | 配置类 | WebMvcConfig（跨域配置） |
| controller | 控制器层 | UsersController, DoctorController, HospitalController, SetmealController, CalendarController, OrdersController, ReportController, HealthController |
| dto | 数据传输对象 | 各种 Request/Response 类 |
| exception | 异常处理 | BusinessException, GlobalExceptionHandler |
| mapper | MyBatis Mapper | 各实体对应的 Mapper 接口 |
| po | 数据库实体 | Users, Doctor, Hospital, Setmeal, Orders 等 |
| service | 业务逻辑层 | 各 Service 接口及其实现 |

### 4.3 统一响应格式

```java
public class ApiResponse<T> {
    private Integer code;    // 状态码：200-成功，其他-失败
    private String message;  // 消息
    private T data;          // 数据
}
```

**响应示例：**

```json
// 成功响应
{
    "code": 200,
    "message": "success",
    "data": { ... }
}

// 失败响应
{
    "code": 400,
    "message": "用户名或密码错误",
    "data": null
}
```

### 4.4 异常处理

```java
// 业务异常
public class BusinessException extends RuntimeException {
    private final Integer code;
    // ...
}

// 全局异常处理器
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ApiResponse<Void> handleBusinessException(BusinessException e) {
        return ApiResponse.failure(e.getCode(), e.getMessage());
    }
    // ...
}
```

### 4.5 配置文件

```yaml
# application.yml
server:
  port: 8080

spring:
  application:
    name: xixin-health
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: ${DB_URL:jdbc:mysql://localhost:3306/tijian?...}
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:123456}

mybatis:
  mapper-locations: classpath:mapper/*.xml
  type-aliases-package: com.xixin.health.po,com.xixin.health.dto
  configuration:
    map-underscore-to-camel-case: true

logging:
  level:
    com.xixin.health.mapper: debug
```

---

## 5. 前端架构

### 5.1 目录结构

```
xixin-frontend/src/
├── api/                    # API 接口封装
│   ├── request.js          # Axios 实例配置
│   ├── user.js             # 用户相关接口
│   ├── doctor.js           # 医生相关接口
│   ├── hospital.js         # 医院相关接口
│   ├── setmeal.js          # 套餐相关接口
│   ├── calendar.js         # 日历相关接口
│   ├── order.js            # 订单相关接口
│   └── report.js           # 报告相关接口
├── assets/                 # 静态资源
│   └── styles/
│       └── global.css      # 全局样式
├── components/             # 公共组件
│   ├── AppHeader.vue       # 顶部导航
│   ├── AppFooter.vue       # 底部信息
│   ├── EmptyState.vue      # 空状态
│   ├── LoadingBlock.vue    # 加载状态
│   └── PageBanner.vue      # 页面横幅
├── layouts/                # 布局组件
│   ├── UserLayout.vue      # 用户端布局
│   └── DoctorLayout.vue    # 医生端布局
├── router/
│   └── index.js            # 路由配置
├── utils/                  # 工具函数
│   ├── auth.js             # 登录态管理
│   ├── storage.js          # sessionStorage 封装
│   ├── format.js           # 格式化工具
│   └── image.js            # 图片资源管理
├── views/                  # 页面视图
│   ├── common/             # 公共页面
│   │   ├── HomeView.vue    # 首页
│   │   └── NotFoundView.vue # 404页面
│   ├── user/               # 用户端页面
│   │   ├── UserLoginView.vue
│   │   ├── UserRegisterView.vue
│   │   ├── HospitalListView.vue
│   │   ├── HospitalDetailView.vue
│   │   ├── SetmealListView.vue
│   │   ├── SetmealDetailView.vue
│   │   ├── AppointmentView.vue
│   │   ├── OrderConfirmView.vue
│   │   ├── MyOrdersView.vue
│   │   ├── ReportListView.vue
│   │   └── ReportDetailView.vue
│   └── doctor/             # 医生端页面
│       ├── DoctorLoginView.vue
│       ├── DoctorOrdersView.vue
│       └── DoctorReportEditView.vue
├── App.vue                 # 根组件
└── main.js                 # 入口文件
```

### 5.2 路由配置

| 路径 | 名称 | 组件 | 权限 |
|------|------|------|------|
| `/` | home | HomeView | 公开 |
| `/login` | user-login | UserLoginView | 游客 |
| `/register` | user-register | UserRegisterView | 公开 |
| `/hospitals` | hospitals | HospitalListView | 公开 |
| `/hospitals/:hpId` | hospital-detail | HospitalDetailView | 公开 |
| `/setmeals` | setmeals | SetmealListView | 需登录 |
| `/setmeals/:smId` | setmeal-detail | SetmealDetailView | 需登录 |
| `/appointment` | appointment | AppointmentView | 需登录 |
| `/order/confirm` | order-confirm | OrderConfirmView | 需登录 |
| `/orders` | orders | MyOrdersView | 需登录 |
| `/reports` | reports | ReportListView | 需登录 |
| `/reports/:orderId` | report-detail | ReportDetailView | 需登录 |
| `/doctor/login` | doctor-login | DoctorLoginView | 医生游客 |
| `/doctor/orders` | doctor-orders | DoctorOrdersView | 需医生登录 |
| `/doctor/reports/:orderId` | doctor-report-edit | DoctorReportEditView | 需医生登录 |

### 5.3 路由守卫

```javascript
router.beforeEach((to) => {
  // 设置页面标题
  document.title = to.meta.title
    ? `${to.meta.title} - 熙心健康体检系统`
    : '熙心健康体检系统'

  // 需要用户登录的页面
  if (to.meta.requiresUser && !isUserLoggedIn()) {
    return { path: '/login', query: { redirect: to.fullPath } }
  }

  // 需要医生登录的页面
  if (to.meta.requiresDoctor && !isDoctorLoggedIn()) {
    return { path: '/doctor/login', query: { redirect: to.fullPath } }
  }

  // 已登录用户访问登录页
  if (to.meta.guestUser && isUserLoggedIn()) {
    return { path: '/' }
  }

  // 已登录医生访问医生登录页
  if (to.meta.guestDoctor && isDoctorLoggedIn()) {
    return { path: '/doctor/orders' }
  }

  return true
})
```

### 5.4 登录态管理

```javascript
// utils/auth.js
const USER_KEY = 'current_user'
const DOCTOR_KEY = 'current_doctor'

// 用户登录态
export function isUserLoggedIn() {
  return !!sessionStorage.getItem(USER_KEY)
}

export function getCurrentUser() {
  const data = sessionStorage.getItem(USER_KEY)
  return data ? JSON.parse(data) : null
}

export function setCurrentUser(user) {
  sessionStorage.setItem(USER_KEY, JSON.stringify(user))
}

export function clearCurrentUser() {
  sessionStorage.removeItem(USER_KEY)
}

// 医生登录态
export function isDoctorLoggedIn() {
  return !!sessionStorage.getItem(DOCTOR_KEY)
}
// ...
```

### 5.5 Vite 配置

```javascript
// vite.config.js
export default defineConfig({
  plugins: [vue()],
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url))
    }
  },
  server: {
    port: 5173,
    proxy: {
      '/api': {
        target: 'http://localhost:8080',
        changeOrigin: true
      }
    }
  }
})
```

---

## 6. API 接口文档

### 6.1 接口总览

所有接口以 `/api` 为前缀，返回统一格式 `ApiResponse<T>`。

### 6.2 健康检查

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/health` | 服务健康检查 |

### 6.3 用户模块 (Users)

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/users/login` | 用户登录 |
| GET | `/api/users/exists/{userId}` | 检查用户是否存在 |
| POST | `/api/users/register` | 用户注册 |
| GET | `/api/users/{userId}` | 获取用户信息 |

**用户登录请求体：**
```json
{
  "userId": "12345672222",
  "password": "123"
}
```

**用户注册请求体：**
```json
{
  "userId": "13900001111",
  "password": "123",
  "realName": "测试用户",
  "sex": 1,
  "identityCard": "110101199001011234",
  "birthday": "1990-01-01",
  "userType": 1
}
```

### 6.4 医生模块 (Doctors)

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/doctors/login` | 医生登录 |
| GET | `/api/doctors/orders` | 获取订单列表 |

**医生登录请求体：**
```json
{
  "docCode": "zzj",
  "password": "123"
}
```

**获取订单参数：**
- `state`: 订单状态（1-未归档，2-已归档）
- `keyword`: 搜索关键字

### 6.5 医院模块 (Hospitals)

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/hospitals` | 获取医院列表 |
| GET | `/api/hospitals/{hpId}` | 获取医院详情 |

**获取医院列表参数：**
- `state`: 医院状态（1-正常营业）

### 6.6 套餐模块 (Setmeals)

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/setmeals` | 获取套餐列表 |
| GET | `/api/setmeals/{smId}` | 获取套餐详情 |

**获取套餐列表参数：**
- `type`: 套餐类型（1-男士套餐，0-女士套餐）

### 6.7 日历模块 (Calendar)

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/calendar` | 获取预约日历 |

**请求参数：**
- `hpId`: 医院ID
- `year`: 年份
- `month`: 月份

### 6.8 订单模块 (Orders)

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/orders` | 创建预约 |
| GET | `/api/orders` | 获取订单列表 |
| GET | `/api/orders/{orderId}` | 获取订单详情 |
| DELETE | `/api/orders/{orderId}` | 取消预约 |

**创建预约请求体：**
```json
{
  "orderDate": "2026-07-05",
  "userId": "12345672222",
  "hpId": 1,
  "smId": 1
}
```

**获取订单列表参数：**
- `userId`: 用户ID
- `state`: 订单状态（可选）

**取消预约参数：**
- `userId`: 用户ID（校验用）

### 6.9 报告模块 (Reports)

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/reports/orders/{orderId}/initialize` | 初始化体检报告 |
| GET | `/api/reports/orders/{orderId}` | 获取体检报告 |
| PUT | `/api/reports/orders/{orderId}/details` | 批量更新报告明细 |
| POST | `/api/reports/orders/{orderId}/complete` | 完成并归档报告 |
| GET | `/api/reports/users/{userId}` | 获取用户已归档报告列表 |

**批量更新报告明细请求体：**
```json
{
  "details": [
    { "cidrId": 1, "value": "120" },
    { "cidrId": 2, "value": "80" }
  ]
}
```

**完成报告请求体：**
```json
{
  "overallResults": [
    { "title": "体检结论", "content": "整体情况良好" },
    { "title": "健康建议", "content": "注意饮食并定期复查" }
  ]
}
```

---

## 7. 业务流程

### 7.1 用户体检预约流程

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│  用户注册    │ ──▶ │  用户登录    │ ──▶ │  浏览医院    │
└─────────────┘     └─────────────┘     └─────────────┘
                                              │
                    ┌─────────────────────────┘
                    ▼
            ┌─────────────┐     ┌─────────────┐     ┌─────────────┐
            │  选择套餐    │ ──▶ │  选择日期    │ ──▶ │  确认预约    │
            └─────────────┘     └─────────────┘     └─────────────┘
                                                          │
                    ┌─────────────────────────────────────┘
                    ▼
            ┌─────────────┐     ┌─────────────┐
            │  查看订单    │ ──▶ │  查看报告    │
            └─────────────┘     └─────────────┘
```

### 7.2 医生报告录入流程

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│  医生登录    │ ──▶ │  查看订单    │ ──▶ │  初始化报告   │
└─────────────┘     └─────────────┘     └─────────────┘
                                              │
                    ┌─────────────────────────┘
                    ▼
            ┌─────────────┐     ┌─────────────┐     ┌─────────────┐
            │  录入明细    │ ──▶ │  填写结论    │ ──▶ │  完成归档    │
            └─────────────┘     └─────────────┘     └─────────────┘
```

### 7.3 订单状态流转

```
创建预约 ──▶ 未归档 (state=1) ──▶ 已归档 (state=2)
              │
              └──▶ 取消预约（物理删除）
```

---

## 8. 部署指南

### 8.1 环境要求

- JDK 17+
- Maven 3.6+
- Node.js 18+
- MySQL 8.x

### 8.2 数据库初始化

```bash
# 导入数据库脚本
mysql -u root -p < database/熙康体检数据库.sql
```

导入后将创建名为 `tijian` 的数据库。

### 8.3 后端启动

```bash
cd xixin-backend

# 设置数据库密码（如果不是默认的 123456）
export DB_PASSWORD=你的MySQL密码

# 编译并启动
mvn clean package -DskipTests
mvn spring-boot:run
```

后端默认运行在 `http://localhost:8080`

### 8.4 前端启动

```bash
cd xixin-frontend

# 安装依赖
npm install

# 开发模式启动
npm run dev
```

前端默认运行在 `http://localhost:5173`

### 8.5 生产构建

```bash
# 后端打包
cd xixin-backend
mvn clean package -DskipTests
# 生成 target/xixin-backend-1.0.0.jar

# 前端打包
cd xixin-frontend
npm run build
# 生成 dist/ 目录
```

---

## 9. 测试账号

| 角色 | 账号 | 密码 |
|------|------|------|
| 普通用户 | `12345672222` | `123` |
| 医生 | `zzj` | `123` |

---

## 附录 A：已知限制

1. **医生-订单关联**：当前数据库没有建立医生、科室和检查项目之间的直接关系，也没有医生负责订单的字段。医生端 `GET /api/doctors/orders` 返回全部符合条件的订单。

2. **取消预约**：课程数据库没有取消状态字段，取消预约采用物理删除方式。

3. **报告明细关联**：`cidetailedreport.ciId` 字段在初始化报告时写入的是 `cireport.cirId`（检查项报告主键），而非原始 `checkitem.ciId`。

4. **无 Token 认证**：系统使用 sessionStorage 管理登录态，没有实现 JWT 等 Token 认证机制。

---

## 附录 B：文件清单

### 后端核心文件

| 文件路径 | 说明 |
|----------|------|
| `XixinHealthApplication.java` | Spring Boot 启动类 |
| `common/ApiResponse.java` | 统一响应封装 |
| `config/WebMvcConfig.java` | 跨域配置 |
| `controller/*.java` | 各模块控制器 |
| `dto/*.java` | 请求/响应 DTO |
| `exception/BusinessException.java` | 业务异常类 |
| `exception/GlobalExceptionHandler.java` | 全局异常处理 |
| `mapper/*.java` | MyBatis Mapper 接口 |
| `po/*.java` | 数据库实体类 |
| `service/*.java` | Service 接口 |
| `service/impl/*.java` | Service 实现 |
| `resources/mapper/*.xml` | MyBatis XML 映射文件 |
| `resources/application.yml` | 应用配置 |

### 前端核心文件

| 文件路径 | 说明 |
|----------|------|
| `main.js` | 应用入口 |
| `App.vue` | 根组件 |
| `router/index.js` | 路由配置 |
| `api/request.js` | Axios 配置 |
| `api/*.js` | 各模块 API |
| `utils/auth.js` | 登录态管理 |
| `layouts/*.vue` | 布局组件 |
| `components/*.vue` | 公共组件 |
| `views/**/*.vue` | 页面视图 |
| `assets/styles/global.css` | 全局样式 |

---

*文档生成日期：2026年7月2日*
