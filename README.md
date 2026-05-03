# 🚀 Jenkins Spring Petclinic CI/CD Pipeline (Shared Library Based)

This project demonstrates a **production-style CI/CD pipeline** using **Jenkins Shared Library** to automate the full lifecycle of **Spring Boot microservices deployment**, including build, test, Docker image creation, publishing, and deployment.

It is designed to showcase **DevOps best practices**, **pipeline reusability**, and **microservices automation at scale**.

---

# 🧱 Architecture Overview

![Project Architecture](ProjectArchitecture.png)

The system follows a modular CI/CD architecture built around **Jenkins Shared Library** to avoid duplicating pipeline logic across services.

## 🔹 Core Components

- Jenkins Shared Library (central pipeline logic)
- Spring Boot Microservices (service-a / service-b / service-c)
- Docker (containerization)
- Jenkins (automation server)

---

## 🔄 High-Level Flow

Developer Push → Jenkins Pipeline → Shared Library → Build/Test → Docker Image → DockerHub → Deployment

---

# 📦 Repository Structure

service-a/
service-b/
service-c/

Each service contains:

- Spring Boot application
- Dockerfile
- Jenkinsfile

---

# 🧠 Shared Library

jenkins-shared-library/
└── vars/
└── springBootTemplate.groovy

Responsibilities:

- Clone repository
- Build application
- Run tests
- Package JAR
- Build Docker image
- Push image to DockerHub
- Deploy container

---

# 🚀 Pipeline Flow

1. Clone repo
2. Change config (port)
3. Compile
4. Test
5. Package
6. Docker build
7. Docker push
8. Deploy

---

# ⚙️ Jenkins Requirements

- JDK 17
- Maven
- Docker
- DockerHub credentials (dockerhub-creds)

---

# 🌐 Ports

- service-a → 8081
- service-b → 8082
- service-c → 8083

---

# 🐳 Dockerfile

FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY target/\*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar", "--server.port=8081"]

---

# 🐳 Images pushed in Dockerhub

![ Images in Dockerhub ](DockerHub.png)

---

# 🧠 Key Idea

Shared Library = pipeline logic  
Service repo = application code  
Jenkinsfile = connector

---
