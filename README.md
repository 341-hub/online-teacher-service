# 📚 online-teach 在线教学平台

基于 **Spring Boot 3.5** + **Java 21** 的全栈在线教学平台后端，集成 **Spring AI 智能课程顾问**、**支付宝支付**、**阿里云 OSS** 等能力，提供完整的在线教育业务解决方案。

---

## 🚀 技术栈

| 类别         | 技术                                      | 版本     |
| ------------ | ----------------------------------------- | -------- |
| 基础框架     | Spring Boot                               | 3.5.10   |
| 编程语言     | Java                                      | 21       |
| ORM          | MyBatis-Plus                              | 3.5.15   |
| 数据库       | MySQL                                     | 8.0.33   |
| 安全框架     | Spring Security + JWT (jjwt)              | -        |
| AI 集成      | Spring AI + 阿里云 DashScope (通义千问)   | 1.1.2    |
| AI 模型      | qwen3-max                                 | -        |
| 支付集成     | 支付宝沙箱支付                            | 4.40.630 |
| 对象存储     | 阿里云 OSS                                | 3.17.4   |
| API 文档     | Knife4j / SpringDoc OpenAPI 3             | 4.5.0    |
| 工具库       | Hutool                                    | 5.8.26   |
| 简化开发     | Lombok                                    | -        |
| 构建部署     | Maven + Docker                            | -        |

---

## ✨ 功能模块

### 📖 课程管理
- 课程 CRUD（新增、编辑、删除、分页查询）
- 按分类筛选、按创建人查询
- 课程状态管理：未发表 / 已发布 / 禁用
- 收费课程与免费课程双模式

### 🤖 AI 智能课程咨询（核心亮点）
- 集成 **Spring AI** + **阿里通义千问 qwen3-max** 大模型
- 流式 SSE 接口 `/ai/consult`，实时返回 AI 回复
- AI 可通过 `@Tool` 注解自动调用后端 API 查询课程数据
- 支持会话记忆，基于 MySQL 持久化存储历史对话
- 自定义流式工具调用管理器，完美处理流式响应中的工具调用聚合

### 💰 支付宝支付
- 基于支付宝沙箱环境的电脑网站支付
- 支持异步通知回调 + 同步跳转
- 密钥通过环境变量注入，保障安全性

### 👤 用户认证与权限
- Spring Security + JWT 无状态认证
- BCrypt 密码加密，24 小时 Token 有效期
- RBAC 三级权限模型：用户 → 角色 → 权限
- OAuth 认证扩展预留

### 📁 媒体文件管理
- 集成阿里云 OSS 对象存储
- 支持最大 5GB 文件上传
- 文件 MD5 校验、审核状态追踪

### ✅ 审核机制
- 课程发布需经过审核流程
- 状态流转：新建 → 审核中 → 审核通过 / 审核未通过
- 媒体文件审核支持

### 📝 其他功能
- 树形教学计划管理
- 选课管理（用户-课程关联）
- 课程评论系统
- 课程分类管理

---

## 📦 项目结构

```
com.hncu.onlineteach
├── config/                  # 配置类
│   ├── AIConfiguration          # Spring AI 配置（ChatClient、记忆、工具调用）
│   ├── AlipayTemplate           # 支付宝支付模板
│   ├── SecurityConfig           # Spring Security 核心配置
│   ├── JwtAuthenticationFilter  # JWT 认证过滤器
│   ├── GlobalExceptionHandler   # 全局异常处理
│   ├── StreamingToolCallingManager  # 自定义流式工具调用管理器
│   └── ...
├── constant/
│   └── AIConstants              # AI 系统提示词
├── controller/              # REST 控制器（15个）
├── mapper/                  # MyBatis-Plus Mapper 接口（14个）
├── pojo/
│   ├── dto/                 # 数据传输对象
│   ├── entity/              # 数据库实体（14张表）
│   └── vo/                  # 视图对象 + 通用结果封装
├── service/                 # 业务服务接口
│   └── serviceimpl/         # 业务服务实现
└── tools/                   # 工具类
    ├── CourseTools           # AI @Tool 回调（课程查询工具）
    ├── JwtUtils              # JWT 令牌工具
    └── UserThreadLocal       # 用户上下文 ThreadLocal
```

### 数据库表（14张）

| 表名           | 说明               |
| -------------- | ------------------ |
| `users`        | 用户表             |
| `course`       | 课程表             |
| `category`     | 课程分类表         |
| `teachplan`    | 教学计划表（树形） |
| `media`        | 媒体文件表         |
| `plan_media`   | 教学计划-媒体关联  |
| `comments`     | 评论表             |
| `orders`       | 订单表             |
| `choose_course`| 选课表             |
| `audit`        | 审核表             |
| `roles`        | 角色表             |
| `user_role`    | 用户-角色关联表    |
| `role_auth`    | 角色权限表         |
| `oauth`        | OAuth 认证表       |

---

## 🔧 快速开始

### 环境要求

- **JDK** 21+
- **Maven** 3.6+
- **MySQL** 8.0+
- **Docker**（可选，用于容器化部署）

### 本地运行

1. **克隆项目**

```bash
git clone <your-repo-url>
cd online-teach
```

2. **配置数据库**

创建数据库并导入表结构：

```sql
CREATE DATABASE online_teach DEFAULT CHARACTER SET utf8mb4;
```

修改 `src/main/resources/application.yaml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://<your-host>:3306/online_teach?useSSL=false&...
    username: <your-username>
    password: <your-password>
```

3. **配置环境变量**

为 AI 和支付功能设置必要的环境变量：

```bash
# 阿里云 DashScope API Key（通义千问）
export DASHSCOPE_API_KEY=your-dashscope-api-key

# 支付宝密钥（可选，不需要支付功能可不配置）
export ALIPAY_MERCHANT_PRIVATE_KEY=your-private-key
export ALIPAY_ALIPAY_PUBLIC_KEY=your-alipay-public-key
```

4. **启动项目**

```bash
mvn spring-boot:run
```

启动后访问：
- 应用地址：`http://localhost:10700`
- API 文档：`http://localhost:10700/swagger-ui.html`

### Docker 部署

项目已配备 Docker 构建配置：

```bash
# 构建镜像
mvn clean package docker:build

# 运行容器
docker run -d \
  -p 10700:10700 \
  -e DASHSCOPE_API_KEY=your-key \
  -e ALIPAY_MERCHANT_PRIVATE_KEY=your-key \
  -e ALIPAY_ALIPAY_PUBLIC_KEY=your-key \
  online-teach:0.0.1-SNAPSHOT
```

---

## 📡 主要接口

| 接口                              | 说明              |
| --------------------------------- | ----------------- |
| `POST /api/auth/login`            | 用户登录（返回JWT）|
| `/ai/consult`                     | AI 智能课程咨询（SSE流式）|
| `/api/course/**`                  | 课程管理 CRUD     |
| `/api/users/**`                   | 用户管理          |
| `/api/category/**`                | 分类管理          |
| `/api/teachplan/**`               | 教学计划管理      |
| `/api/orders/**`                  | 订单管理          |
| `/alipay/notify`                  | 支付宝异步通知    |
| `/api/comments/**`                | 评论管理          |
| `/api/media/**`                   | 媒体文件管理      |
| `/api/audit/**`                   | 审核管理          |

---

## 🔐 认证说明

- 接口除登录外均需携带 JWT Token
- Token 通过请求头传递：`Authorization: <token>`
- Token 有效期 24 小时
- 登录接口返回 `token`、`userInfo`（含用户信息 + 角色信息）

---

## 🤖 AI 智能咨询工作流程

```
用户提问 → SSE流式请求 /ai/consult
    → Spring AI ChatClient 流式调用通义千问
    → AI 判断是否需要调用工具
        → 需要：调用 CourseTools (@Tool) 查询数据库
            → 查询课程列表/课程详情/分类列表
            → 结果返回给 AI 继续生成回答
        → 不需要：直接生成回答
    → 流式返回给前端展示
```

---

## ⚙️ 关键配置说明

| 配置项                              | 说明                    |
| ----------------------------------- | ----------------------- |
| `server.port`                       | 服务端口，默认 `10700`  |
| `spring.ai.openai.api-key`          | DashScope API Key（环境变量注入）|
| `spring.ai.openai.base-url`         | DashScope 兼容模式地址  |
| `spring.ai.chat.options.model`      | 模型名称 `qwen3-max`    |
| `spring.servlet.multipart.max-file-size` | 文件上传上限 5GB    |
| `alipay.gatewayUrl`                 | 支付宝沙箱网关地址      |

---

## 📄 License

本项目仅供学习交流使用。
