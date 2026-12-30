<div align="center">

# Web-Based Calculator

A full-stack calculator with a Spring Boot backend and AngularJS frontend, inspired by the Windows Calculator interface.

[![CI](https://img.shields.io/github/actions/workflow/status/janamirashed/calculator-app/ci.yml?branch=main&style=flat-square&label=CI)](https://github.com/janamirashed/calculator-app/actions/workflows/ci.yml)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![AngularJS](https://img.shields.io/badge/AngularJS-1.8-E23237?style=flat-square&logo=angularjs&logoColor=white)](https://angularjs.org/)

<sub>
<a href="#demo"><b>Demo</b></a> &nbsp;·&nbsp;
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#features">Features</a> &nbsp;·&nbsp;
<a href="#project-structure">Structure</a> &nbsp;·&nbsp;
<a href="#running-locally">Run Locally</a>
</sub>

</div>

---

## Overview

A calculator application where the frontend handles user input and UI state while expression evaluation is delegated to a Spring Boot REST API (`POST /api/calculate`). The backend uses a stack-based algorithm with operator precedence and division-by-zero protection.

## Demo

<p align="center">
  <img src="docs/demo.gif" alt="Web-Based Calculator motion-graphics demo" width="100%">
</p>

<p align="center">
  <sub>Full-resolution 1080p60 video: <a href="docs/demo.mp4">docs/demo.mp4</a> &nbsp;·&nbsp; Static preview: <a href="docs/screenshot.png">docs/screenshot.png</a></sub>
</p>

## Features

- Basic operations: addition, subtraction, multiplication, division
- Advanced operations: square, square root, reciprocal, percentage, sign toggle
- Stack-based expression evaluator with operator precedence and parentheses support
- Division-by-zero protection and clean error recovery
- Backspace, clear (`C` / `CE`), and real-time display updates
- JUnit 5 unit tests running automatically via GitHub Actions CI

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| Frontend | AngularJS 1.8.2, HTML5, CSS3 |
| Backend | Java 17, Spring Boot 3.5.6 |
| API | RESTful HTTP (`POST /api/calculate`) |
| Testing & CI | JUnit 5, Maven, GitHub Actions |

## Project Structure

<details>
<summary><b>View directory tree</b></summary>

```text
calculator-app/
├── .github/workflows/
│   └── ci.yml                                # Maven test workflow
├── docs/
│   ├── demo.gif                              # Auto-looping motion-graphics demo
│   ├── demo.mp4                              # Full-res 1080p60 H.264 video
│   └── screenshot.png                        # UI preview
├── src/
│   ├── main/
│   │   ├── java/com/example/calculator_backend/
│   │   │   ├── CalculatorBackendApplication.java
│   │   │   ├── controller/CalculatorController.java
│   │   │   ├── model/CalculationRequest.java
│   │   │   └── service/CalculatorService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           ├── index.html
│   │           ├── css/style.css
│   │           └── js/app.js
│   └── test/java/com/example/calculator_backend/
│       ├── CalculatorBackendApplicationTests.java
│       └── service/CalculatorServiceTest.java
├── mvnw
├── mvnw.cmd
└── pom.xml
```

</details>

## Running Locally

**Prerequisites:** Java 17+

```bash
# Run the application
./mvnw spring-boot:run

# Run unit tests
./mvnw test
```

Open `http://localhost:8080` in your browser.

---

<div align="center">
<sub>
<strong>Jana Rashed</strong> &nbsp;·&nbsp;
<a href="https://github.com/janamirashed">GitHub</a> &nbsp;·&nbsp;
<a href="https://www.linkedin.com/in/jana-rashed/">LinkedIn</a> &nbsp;·&nbsp;
<a href="https://janamirashed.github.io/my-portfolio/">Portfolio</a>
</sub>
</div>
