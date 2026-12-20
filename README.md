# 🚀 Spring Cloud Config Server & Client

**Centralized Configuration Management for Spring Boot Microservices using Spring Cloud Config.**

## ⚡ Project Overview

This project demonstrates centralized configuration management using Spring Cloud Config Server and Config Client.

Configuration properties are maintained in a GitHub repository and dynamically fetched by Spring Boot applications through the Config Server.

## 🛠️ Tech Stack

- Java 17 / 21
- Spring Boot
- Spring Cloud Config Server
- Spring Cloud Config Client
- Git & GitHub
- Maven

## 🔄 Architecture

```text
       GitHub Repository
        (greet.yml)
              |
              ▼
       Config Server
        Port: 8888
              |
              ▼
        Config Client
         (Greet API)
        Port: 9091
              |
              ▼
        REST Controller
              |
              ▼
       External Properties
```

## 📂 GitHub Configuration

**Repository:** `Config_Properties`

**File:** `greet.yml`

```yaml
msg1: Good Morning Aman !
msg2: Welcome to Spring Cloud Config
```

## ⚙️ Config Server

Enable Config Server:

```java
@EnableConfigServer
@SpringBootApplication
public class ConfigServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(
            ConfigServerApplication.class, args);
    }
}
```

**application.yml**

```yaml
server:
  port: 8888

spring:
  application:
    name: config-server
  cloud:
    config:
      server:
        git:
          uri: https://github.com/Abdul8923/Config_Properties
          default-label: main
```

## ⚙️ Config Client

**application.yml**

```yaml
server:
  port: 9091

spring:
  application:
    name: greet

  config:
    import: "configserver:http://localhost:8888"
```

## ▶️ Run the Applications

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Start Config Server**

```bash
mvn spring-boot:run
```

**3. Start Greet API**

```bash
mvn spring-boot:run
```

*Run each command inside its respective project directory. Start Config Server first.*

## 🧪 Test Using Postman

**Config Server Endpoint**

```http
GET http://localhost:8888/greet/default
```

**Greet API Endpoint**

```http
GET http://localhost:9091/greet
```

**Expected Response**

```text
Good Morning Aman !
```

## 🎯 Learning Outcomes

- Centralized configuration management.
- Integrating GitHub with Spring Cloud Config.
- Config Server and Config Client communication.
- Using `spring.config.import`.
- Externalizing microservice configurations.
- Managing application properties centrally.

---

**👨‍💻 Author:** Sheikh Abdul Jabbar

**📌 Project:** Spring Cloud Config Server & Client Integration
