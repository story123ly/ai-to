## 🤖 项目二：AI 辅助待办事项系统（个人项目）

### 📌 项目简介
轻量级任务管理后端，模拟“AI 助手”为用户提供自然语言建议（如“建议今晚8点前完成”），验证 AI 能力在工程系统中的集成路径。

### 🔧 核心功能
- 待办事项的增删改查（CRUD）  
- **Redis 缓存**：缓存任务列表，二次查询响应 <5ms  
- **模拟 AI 建议接口**：`GET /api/todos/{id}/suggest` 返回自然语言提示  
- 全流程通过 IDEA HTTP Client 测试，无需前端依赖  

### ⚙️ 技术实现
- **后端框架**：Spring Boot 3.3 + Spring Data JPA  
- **数据存储**：MySQL 持久化任务数据  
- **缓存层**：Redis 缓存 `all_todos`，写操作后主动失效  
- **开发工具**：全程使用 GitHub Copilot 辅助生成 DAO、DTO 及工具类  

### 💡 AI 工程价值
> 本项目作为 **AI 能力工程化预研原型**，验证了以下链路：
> ```
> 用户输入 → 后端接收 → 调用大模型 API → 返回结构化建议 → 缓存/落库
> ```
> 未来可无缝接入 **Qwen/Qwen-VL API** 或本地 Embedding 模型，用于养老系统等真实场景。

---

## 🛠️ 公共技术栈

|
 类别       
|
 技术/工具                     
|
|
------------
|
------------------------------
|
|
 编程语言   
|
 Java 17                      
|
|
 后端框架   
|
 Spring Boot, Spring Data JPA 
|
|
 数据库     
|
 MySQL 8                      
|
|
 缓存       
|
 Redis 7                      
|
|
 构建工具   
|
 Maven                        
|
|
 开发环境   
|
 IntelliJ IDEA                
|
|
 AI 辅助    
|
 GitHub Copilot / 通义灵码     
|
|
 接口测试   
|
 IDEA HTTP Client / Postman   
|

---

## 📦 快速启动（以 AI Todo 为例）

1. **启动依赖服务**
   ```bash
   # MySQL
   docker run -d --name mysql-todo -e MYSQL_ROOT_PASSWORD=123456 -e MYSQL_DATABASE=todo_ai -p 3306:3306 mysql:8.0

   # Redis
   docker run -d --name redis-todo -p 6379:6379 redis
