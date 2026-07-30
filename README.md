<div align="center">

# Web-Based Calculator

**A full-stack calculator with a Spring Boot backend and AngularJS frontend, inspired by the Windows Calculator interface.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![AngularJS](https://img.shields.io/badge/AngularJS-E23237?style=for-the-badge&logo=angularjs&logoColor=white)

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
|-------|------------|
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

## Author

Jana Rashed — [GitHub](https://github.com/janamirashed) · [LinkedIn](https://www.linkedin.com/in/jana-rashed/)
