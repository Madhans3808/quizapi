# Quiz API

A quiz web app built with Java and Spring Boot.

## Features
- Quiz page that loads questions from a REST API
- The answers are checked on the server, so they are never sent to the browser

## Endpoints
- GET /questions: list all questions
- GET /questions/{id}: get one question
- POST /questions: add a question
- PUT /questions/{id}: replace a question
- PATCH /questions/{id}: change some fields of a question
- DELETE /questions/{id}: delete a question
- POST /submit: send answers and get the score

## How to run
1. Run `.\mvnw spring-boot:run`
2. Open http://localhost:8080/front.html

## Note
Questions are stored in memory, so they reset when the server restarts.
