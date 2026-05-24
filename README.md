MyBatis Demo (Spring Boot)

- Java: 17
- Spring Boot: 3.1.4
- MyBatis starter
- MySQL: 本地，用户 101 / 密码 123456，数据库 demo_db

使用方法：
1. 使用有权限的 MySQL 用户（例如 root）执行 db-init.sql；
2. 在项目根运行： mvn clean package && mvn spring-boot:run
3. 或在 IntelliJ 中导入为 Maven 项目并运行 com.example.demo.Application
API:
GET  /api/users
GET  /api/users/{id}
POST /api/users  (JSON body: {"name":"X","email":"x@x.com"})
