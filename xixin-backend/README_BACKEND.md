# 熙心健康体检系统后端说明

## 使用技术

- JDK 17
- Spring Boot 3.2.5
- Spring MVC
- MyBatis 3.0.3 Starter
- MySQL Connector/J
- Lombok
- Bean Validation

## 项目目录

```text
src/main/java/com/xixin/health
├── common          统一响应
├── config          跨域配置
├── controller      API 控制器
├── dto             请求和响应 DTO
├── exception       业务异常和全局异常处理
├── mapper          MyBatis Mapper 接口
├── po              数据库实体
├── service         Service 接口
└── service/impl    Service 实现

src/main/resources
├── application.yml
└── mapper          MyBatis XML
```

## 数据库配置方法

数据库要求：

- host: `localhost`
- port: `3306`
- database: `tijian`

当前配置支持环境变量：

```yaml
spring.datasource.url: ${DB_URL:jdbc:mysql://localhost:3306/tijian?...}
spring.datasource.username: ${DB_USERNAME:root}
spring.datasource.password: ${DB_PASSWORD:123456}
```

如果你的 MySQL root 密码不是 `123456`，请用以下任一方式配置：

```bash
export DB_PASSWORD=你的MySQL密码
mvn spring-boot:run
```

或直接修改 `src/main/resources/application.yml` 中的默认密码。课程要求中的 `CHANGE_ME` 表示这里需要换成你本机真实 MySQL 密码。

## Mac 启动方式

```bash
cd xixin-health-system/xixin-backend
mvn clean package -DskipTests
mvn spring-boot:run
```

如果端口 8080 被占用，先释放占用进程。检查命令：

```bash
lsof -nP -iTCP:8080 -sTCP:LISTEN
```

## 接口清单

- `GET /api/health`
- `POST /api/users/login`
- `GET /api/users/exists/{userId}`
- `POST /api/users/register`
- `GET /api/users/{userId}`
- `POST /api/doctors/login`
- `GET /api/doctors/orders?state=1&keyword=汪`
- `GET /api/hospitals?state=1`
- `GET /api/hospitals/{hpId}`
- `GET /api/setmeals?type=1`
- `GET /api/setmeals/{smId}`
- `GET /api/calendar?hpId=1&year=2026&month=7`
- `POST /api/orders`
- `GET /api/orders?userId=12345672222&state=1`
- `GET /api/orders/{orderId}`
- `DELETE /api/orders/{orderId}?userId=12345672222`
- `POST /api/reports/orders/{orderId}/initialize`
- `GET /api/reports/orders/{orderId}`
- `PUT /api/reports/orders/{orderId}/details`
- `POST /api/reports/orders/{orderId}/complete`
- `GET /api/reports/users/{userId}`

## 请求 JSON 示例

用户登录：

```json
{
  "userId": "12345672222",
  "password": "123"
}
```

用户注册：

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

医生登录：

```json
{
  "docCode": "zzj",
  "password": "123"
}
```

创建预约：

```json
{
  "orderDate": "2026-07-05",
  "userId": "12345672222",
  "hpId": 1,
  "smId": 1
}
```

批量保存报告明细：

```json
{
  "details": [
    {
      "cidrId": 1,
      "value": "120"
    },
    {
      "cidrId": 2,
      "value": "80"
    }
  ]
}
```

完成体检报告：

```json
{
  "overallResults": [
    {
      "title": "体检结论",
      "content": "整体情况良好"
    },
    {
      "title": "健康建议",
      "content": "注意饮食并定期复查"
    }
  ]
}
```

## 测试账号

用户：

- `userId`: `12345672222`
- `password`: `123`

医生：

- `docCode`: `zzj`
- `password`: `123`

## 已知数据库设计限制

当前数据库没有建立医生、科室和检查项目之间的直接关系，也没有医生负责订单的字段。因此医生端 `GET /api/doctors/orders` 按当前版本返回全部符合 `state` 和 `keyword` 条件的订单。

课程数据库没有取消状态字段，取消预约按要求使用物理删除。

`cidetailedreport.ciId` 在数据库说明中表示“所属检查项报告编号”，后端初始化报告时写入的是 `cireport.cirId`，不是原始 `checkitem.ciId`。

## Apifox 测试顺序

1. `GET /api/health`
2. `POST /api/users/login`
3. `POST /api/doctors/login`
4. `GET /api/hospitals`
5. `GET /api/setmeals?type=1`
6. `GET /api/setmeals/{smId}`
7. `GET /api/calendar?hpId=1&year=2026&month=7`
8. `POST /api/orders`
9. `GET /api/orders?userId=12345672222`
10. `POST /api/reports/orders/{orderId}/initialize`
11. `PUT /api/reports/orders/{orderId}/details`
12. `POST /api/reports/orders/{orderId}/complete`
13. `GET /api/reports/users/{userId}`

## Maven 启动命令

```bash
mvn clean package -DskipTests
mvn spring-boot:run
```
