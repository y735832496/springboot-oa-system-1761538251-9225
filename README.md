# SpringBoot OA System

## 项目描述
Initialize the Spring Boot project with necessary dependencies and configurations.

## 技术栈
Spring Boot, Spring MVC, Spring Data JPA, MySQL, HTML, CSS, JavaScript, React/Angular/Vue.js (front-end framework)

## 文件结构
- output/SpringBoot OA System/src/main/java/com/example/oa/OaApplication.java: SpringBoot主应用类 - Initialize the Spring Boot project with necessary dependencies and configurations.
- output/SpringBoot OA System/src/main/java/com/example/oa/controllers/EmployeeController.java: 员工管理Controller - 包含增删改查接口
- output/SpringBoot OA System/src/main/java/com/example/oa/controllers/LeaveController.java: 请假管理Controller - 包含请假申请和审批接口
- output/SpringBoot OA System/src/main/java/com/example/oa/controllers/PerformanceController.java: 绩效考核Controller - 包含绩效打分接口
- output/SpringBoot OA System/src/main/java/com/example/oa/controllers/ProjectController.java: 项目管理Controller - 包含项目管理接口
- output/SpringBoot OA System/src/main/java/com/example/oa/services/EmployeeService.java: 员工管理Service - 业务逻辑层
- output/SpringBoot OA System/src/main/java/com/example/oa/models/Employee.java: 员工实体类 - 员工数据模型
- output/SpringBoot OA System/src/main/java/com/example/oa/models/LeaveRequest.java: 请假申请实体类 - 请假数据模型
- output/SpringBoot OA System/src/main/java/com/example/oa/repositories/EmployeeRepository.java: 员工数据访问层 - JPA Repository
- output/SpringBoot OA System/src/main/resources/application.properties: SpringBoot配置文件 - 数据库连接等配置
- output/SpringBoot OA System/pom.xml: Maven项目配置文件 - 依赖管理

## 安装和运行

### 安装依赖
```bash
pip install -r requirements.txt
```

### 运行项目
```bash
python main.py
```

## 开发说明
此项目由Manus多AI Agent系统自动生成。
