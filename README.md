<div align="center">

# Web-Based Calculator

**A full-stack calculator with a Spring Boot backend and AngularJS frontend, inspired by the Windows Calculator interface.**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![AngularJS](https://img.shields.io/badge/AngularJS-E23237?style=flat-square&logo=angularjs&logoColor=white)](https://angularjs.org/)

<sub>
<a href="#overview">Overview</a> &nbsp;·&nbsp;
<a href="#features">Features</a> &nbsp;·&nbsp;
<a href="#tech-stack">Tech Stack</a> &nbsp;·&nbsp;
<a href="#running-locally">Run Locally</a>
</sub>

</div>

---

## Overview

A calculator application where the frontend handles user input and UI state while all expression evaluation is delegated to a Spring Boot REST API. The backend uses a stack-based algorithm with correct operator precedence handling.

---

## Features

- Basic operations: addition, subtraction, multiplication, division
- Advanced operations: square, square root, reciprocal, percentage, sign toggle
- Stack-based expression evaluator with operator precedence
- Division by zero protection
- Backspace and clear (C/CE) support
- Real-time display updates

---

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| Frontend | AngularJS 1.8.2, HTML5, CSS3 |
| Backend | Java 17, Spring Boot 3.x |
| API | RESTful HTTP (POST `/api/calculate`) |
| Build | Maven |

---

## Running Locally

**Prerequisites:** Java 17+, Maven

```bash
cd Calculator_Backend
./mvnw spring-boot:run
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
