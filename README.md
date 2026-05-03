# 🚀 Jenkins Spring Petclinic CI/CD Pipeline (Shared Library Based)

This project demonstrates a complete CI/CD pipeline using Jenkins Shared
Library to automate build, test, Dockerization, and deployment of Spring
Boot microservices.

------------------------------------------------------------------------

# 🧱 Architecture Overview

We built a reusable CI/CD system using:

-   Jenkins Shared Library (pipeline template)
-   Spring Boot microservices (service-a / service-b / service-c)
-   Docker for containerization
-   Jenkins for automation

------------------------------------------------------------------------

# 📦 Repositories Structure

service-a service-b service-c

Each service contains: - Spring Boot application - Dockerfile -
Jenkinsfile

------------------------------------------------------------------------

# ⚙️ Shared Library

jenkins-shared-library/ └── vars/ └── springBootTemplate.groovy

Responsibilities: - Clone repository - Build application - Run tests -
Package JAR - Build Docker image - Push image to DockerHub - Deploy
container

------------------------------------------------------------------------

# 🚀 Pipeline Flow

1.  Clone repo
2.  Change config (port)
3.  Compile
4.  Test
5.  Package
6.  Docker build
7.  Docker push
8.  Deploy

------------------------------------------------------------------------

# 🔧 Configuration

Jenkins must have: - JDK 17 - Maven - Docker installed - DockerHub
credentials (dockerhub-creds)

------------------------------------------------------------------------

# 🌐 Ports

service-a → 8081\
service-b → 8082\
service-c → 8083

------------------------------------------------------------------------

# 🧠 Key Idea

Shared Library = pipeline logic\
Service repo = application code\
Jenkinsfile = connector

------------------------------------------------------------------------

# 🚀 Author

Adham Khaled
