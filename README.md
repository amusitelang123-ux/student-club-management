# 学生社团管理系统

基于 Spring Boot 的学生社团管理系统，支持学生、社团、成员的管理，并提供完整的增删改查及历史记录追踪功能。

## 技术栈

- **后端框架**：Spring Boot 3.2.5
- **数据持久化**：Spring Data JPA
- **数据库**：MySQL 8.0+
- **构建工具**：Maven
- **Java 版本**：17

## 功能模块

- 🔐 **管理员登录** - 管理员身份验证与会话管理
- 👤 **学生管理** - 学生信息的增删改查，删除自动记录到历史表
- 🏫 **社团管理** - 社团信息的增删改查，删除自动记录到历史表
- 👥 **成员管理** - 社团成员关联管理，支持按角色筛选
- 📋 **历史记录** - 被删除数据的完整追踪与查看

## 项目结构

```
src/main/java/com/club/
├── Application.java          # 启动类
├── ServletInitializer.java   # WAR 部署入口
├── entity/                   # JPA 实体类
│   ├── Admin.java
│   ├── Student.java
│   ├── Club.java
│   ├── Member.java
│   ├── StudentHistory.java
│   ├── ClubHistory.java
│   └── MemberHistory.java
├── repository/               # Spring Data JPA 仓库
├── service/                  # 业务逻辑层
├── controller/               # RESTful API 控制器
├── dto/                      # 数据传输对象
└── filter/                   # 过滤器（用户/管理员）
```

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 数据库初始化

运行 `sql/init.sql` 脚本创建数据库和表结构：

```bash
mysql -u root -p < sql/init.sql
```

### 配置文件

在 `src/main/resources/application.properties` 中配置数据库连接：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_club
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 运行项目

```bash
mvn spring-boot:run
```

项目启动后访问：`http://localhost:8080`

### 默认管理员账号

- 用户名：`admin`
- 密码：`admin123`

## API 接口

| 模块     | 端点                    | 说明           |
| -------- | ----------------------- | -------------- |
| 登录     | `POST /login`           | 管理员登录     |
| 学生管理 | `GET/POST /api/students` | 学生列表/新增  |
| 学生管理 | `PUT/DELETE /api/students/{id}` | 学生修改/删除 |
| 社团管理 | `GET/POST /api/clubs`    | 社团列表/新增  |
| 社团管理 | `PUT/DELETE /api/clubs/{id}`    | 社团修改/删除 |
| 成员管理 | `GET/POST /api/members`  | 成员列表/新增  |
| 成员管理 | `PUT/DELETE /api/members/{id}`  | 成员修改/删除 |
| 历史记录 | `GET /api/histories/students`  | 学生删除历史 |
| 历史记录 | `GET /api/histories/clubs`     | 社团删除历史 |
| 历史记录 | `GET /api/histories/members`   | 成员删除历史 |

## 许可证

本项目采用 [MIT License](LICENSE) 开源。
