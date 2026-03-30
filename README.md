# AWS Practice: Spring Boot Simple Web Server

A minimal Spring Boot web server for learning AWS deployment. This project is designed to be built as a JAR, uploaded to an S3 bucket, and run on an EC2 instance as a simple web server.

---

## Features

- **REST Endpoints:**
  - `GET /actuator/health` – Health check (200 OK if running)
  - `GET /hello` – Returns a simple string response (200 OK)
    
- **AWS Deployment:**
  - Build JAR → Upload to S3 → Run on EC2

---

## Prerequisites

- Java 21+
- Maven 3.8+


