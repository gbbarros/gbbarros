# Spring Boot starter template: design

## Intent
A bare starter template to copy when beginning a new Spring Boot project.

## Goals
- Spring Boot 4.2.0, Java 25, Maven (with Maven wrapper)
- One trivial endpoint
- Exactly one test class, which calls that endpoint

## Non-goals
Actuator, Docker, CI, database, security.

## Anti-goal
Anything you'd have to delete before starting real work, beyond the hello endpoint.

## Approaches
- **A. Bare template (chosen):** smallest, easy to copy; extras added as needed.
- **B. Production-ready:** adds health checks, Dockerfile, CI; more to maintain or strip out.
- **C. Raw start.spring.io output:** quickest, but its test only checks that the app starts.

## Design
- `pom.xml`: parent `spring-boot-starter-parent` 4.2.0, web and web-test starters
- `mvnw`, `mvnw.cmd`, `.mvn/`
- `Application.java`
- `HelloController.java`: `GET /hello` returns `{"message":"Hello, World!"}`
- `HelloControllerTest.java`: asserts status 200 and that body
- `README.md` (how to run and test), `.gitignore` (includes `target/`, `.idea/`)

## Builder's calls (changeable)
- groupId `com.example`, artifactId `starter`, package `com.example.starter`
- Project lives at the repository root
- Exact starter artifact names are taken from a start.spring.io 4.2.0 reference

## Done when
`./mvnw test` passes and `GET /hello` responds on a running app.
