# Ansible Lab

This repository contains a containerized Java/Spring Boot application created as part of a practical DevOps and Infrastructure Automation lab. The goal of the project is to serve as a lightweight target workload for testing automated provisioning, configuration management with Ansible, container packaging, and Continuous Integration workflows.

## Overview of What Was Built

- **REST API Application:** Developed a minimal web service using **Java 21** and **Spring Boot 4.2.0** (`spring-boot-starter-webmvc`) exposing `/hello` and `/health` endpoints to validate service availability and deployment health after automated provisioning.
- **Containerization:** Created a `Dockerfile` based on the lightweight `eclipse-temurin:21-jre` runtime image, packaging the compiled Maven artifact to run consistently across target environments.
- **CI Pipeline (GitHub Actions):** Configured an automated workflow (`.github/workflows/ci.yml`) triggered on pushes and pull requests to `main`. The pipeline sets up Temurin JDK 21, compiles and verifies the application via Maven (`mvn clean verify`), and builds a Docker image tagged with the commit SHA (`ansible-lab:${{ github.sha }}`).
- **Build & Test Baseline:** Structured the project with the Maven Wrapper (`./mvnw`) for reproducible builds without requiring a pre-installed Maven binary, along with an integration context test (`AnsibleLabApplicationTests`) to ensure application startup integrity during CI runs.

## Technologies Used

- **Language & Framework:** Java 21, Spring Boot 4.2.0
- **Build & Dependency Management:** Maven (Maven Wrapper)
- **Containers:** Docker (`eclipse-temurin:21-jre`)
- **CI/CD:** GitHub Actions
- **Target Use Case:** Ansible configuration management & automated deployment target
