<<<<<<< HEAD
# Task Manager · Java 后端实战项目

一个从零搭建的 Spring Boot 任务管理系统，覆盖 REST API、MySQL 持久化、MyBatis-Plus 分页与条件查询、参数校验、事务、JWT 登录鉴权等 Java 后端核心能力。

## 技术栈

| 类别 | 技术 | 版本 |
|---|---|---|
| 语言 | Java | 17（本地 JDK 19 运行） |
| 框架 | Spring Boot | 4.2.0 |
| Web | spring-boot-starter-webmvc | 4.2.0 |
| ORM | MyBatis-Plus（Spring Boot 4 专用 starter） | 3.5.19 |
| 分页插件 | mybatis-plus-jsqlparser | 3.5.19 |
| 数据库 | MySQL | 8.4.11 LTS |
| 参数校验 | spring-boot-starter-validation | 4.2.0 |
| 密码加密 | spring-security-crypto（BCrypt） | 7.2.0 |
| 鉴权 | JJWT（HS384） | 0.12.7 |
| 构建 | Maven | 3.10.0 |

## 核心功能

- **任务 CRUD**：`GET /tasks`、`GET /tasks/{id}`、`POST /tasks`、`PUT /tasks/{id}`、`DELETE /tasks/{id}`
- **分页 + 多条件查询**：`GET /tasks/page`，支持 `pageNum`、`pageSize`、`status`、`priority`、`keyword` 自由组合
- **参数校验**：`@NotBlank` / `@Size` / `@Min` / `@Max` + `@Valid`，失败统一返回 **HTTP 400**
- **统一响应与异常处理**：`Result<T>` 封装 `code / message / data`；`@RestControllerAdvice` 统一处理校验异常、业务异常、未授权异常
- **用户注册 / 登录**：BCrypt 加盐哈希存储密码，登录签发 JWT（24 小时有效）
- **接口鉴权**：`HandlerInterceptor` 解析 `Authorization: Bearer <token>`，白名单放行注册/登录，解析出的 `userId`、`username` 写入 request attributes 供 Controller 使用
- **自动填充审计字段**：`MetaObjectHandler` 自动写入 `createdAt` / `updatedAt`
- **事务示例**：`AccountService.transfer()` 用 `@Transactional` 保证转账原子性

## 接口一览

| 方法 | 路径 | 说明 | 需要 Token |
|---|---|---|---|
| POST | `/auth/register` | 注册并签发 JWT | 否 |
| POST | `/auth/login` | 登录并签发 JWT | 否 |
| GET | `/tasks` | 查询全部任务 | 是 |
| GET | `/tasks/{id}` | 按 id 查询任务 | 是 |
| GET | `/tasks/page` | 分页 + 条件查询 | 是 |
| POST | `/tasks` | 新增任务 | 是 |
| PUT | `/tasks/{id}` | 修改任务 | 是 |
| DELETE | `/tasks/{id}` | 删除任务 | 是 |
| GET | `/tasks/whoami` | 返回当前登录用户 | 是 |

请求头格式：

```http
Authorization: Bearer <登录接口返回的纯 token 字符串>
```

> 注意：`<...>` 只是文档占位符，实际请求中不要把尖括号一起发出去。

## 数据库设计

```sql
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    age INT
);

CREATE TABLE IF NOT EXISTS app_user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS tasks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    status INT NOT NULL DEFAULT 0 COMMENT '0待办 1进行中 2已完成',
    priority INT NOT NULL DEFAULT 1 COMMENT '1低 2中 3高',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

`tasks` 和 `app_user` 由 `src/main/resources/schema.sql` 在启动时自动建表（`spring.sql.init.mode: always`）。

## 本地运行

1. 安装 Java 17+、Maven 3.8+、MySQL 8.x
2. 创建数据库：
   ```sql
   CREATE DATABASE IF NOT EXISTS first_week DEFAULT CHARACTER SET utf8mb4;
   ```
3. 复制 `src/main/resources/application.example.yml` 为 `src/main/resources/application.yml`，并填入自己的数据库密码（该文件已在 `.gitignore` 中，不会被提交）
4. 启动应用：
   ```bash
   mvn spring-boot:run
   ```
5. 调用 `POST /auth/login`（默认账号 `admin` / `123456`）拿到 token，然后带上 `Authorization: Bearer <token>` 访问 `/tasks` 系列接口

仓库内附 `requests.http`，用 VS Code 的 REST Client 插件打开即可按请求顺序测试：先执行「登录」，它会自动把 token 存到 `{{token}}` 变量供后续请求使用。

## 项目结构

```text
src/main/java/com/example/first_week/
├── FirstWeekApplication.java   # 启动类，@MapperScan
├── MybatisPlusConfig.java      # 分页拦截器 + MetaObjectHandler
├── WebConfig.java              # 注册鉴权拦截器与白名单
├── AuthInterceptor.java        # 解析 JWT、写入当前用户
├── JwtUtil.java                # JWT 签发与解析
├── AuthController / AuthService / AuthRequest / AppUser / AppUserMapper
├── TaskController / TaskService / Task / TaskMapper
├── Result.java                 # 统一响应体
├── GlobalExceptionHandler.java # 全局异常处理
└── AccountService.java         # @Transactional 事务示例
```

## 可继续优化的方向

- JWT Secret 外置到配置/环境变量，增加 refresh token 与主动登出（黑名单）
- 基于角色做方法级权限控制（如 `@PreAuthorize`）
- 任务按用户隔离：创建时记录 `created_by`，查询时带上 `userId` 条件
- 用 Docker Compose 编排 MySQL 与应用，实现一键启动
- 补充单元测试与集成测试

## 学习阶段保留的演示接口

项目由第一周练习逐步演进而来，以下基础接口仍保留（均需 Token）：

- `GET /user?name=xxx` — 查询参数示例（`@RequestParam`）
- `GET /user/{id}` — 路径参数示例（`@PathVariable`）
- `POST /user` — JSON 请求体示例（`@RequestBody`）
- `GET /app` — 读取 `@Value("${app.name}")` 配置示例
- `GET /db/users`、`GET /db/accounts` — MyBatis-Plus `selectList` 示例
- `GET /users/age?min=20`、`GET /users/search?keyword=o`、`GET /users/filter` — `LambdaQueryWrapper` 条件查询示例
- `GET /transfer` — `@Transactional` 事务示例
