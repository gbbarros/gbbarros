# Spring Boot Starter Template Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** A bare Spring Boot starter template with one endpoint and one test class.

**Architecture:** A single Maven module at the repository root: an application class, one REST controller, one web-slice test.

**Tech Stack:** Java 25, Spring Boot 4.2.0, Maven via wrapper.

**Spec:** `docs/superpowers/specs/2026-12-09-springboot-starter-design.md`

## Global Constraints

- `spring-boot-starter-parent` 4.2.0, `java.version` 25
- groupId `com.example`, artifactId `starter`, package `com.example.starter`
- Dependencies: only `spring-boot-starter-webmvc` and `spring-boot-starter-webmvc-test` (test scope)
- Exactly one test class
- No Actuator, Docker, CI, database or security

## Review Focus

None. The one endpoint takes no input.

---

### Task 1: Project with `GET /hello`

**Files:**
- Create: `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`, `.gitattributes`, `.gitignore`, `README.md`
- Create: `src/main/java/com/example/starter/Application.java`
- Create: `src/main/java/com/example/starter/HelloController.java`
- Test: `src/test/java/com/example/starter/HelloControllerTest.java`

**Interfaces:**
- Produces: `GET /hello` returning `{"message":"Hello, World!"}`

- [ ] **Step 1: Set up the build**

Download the reference into a new empty directory in the scratchpad:
`https://start.spring.io/starter.zip?type=maven-project&bootVersion=4.2.0&javaVersion=25&dependencies=web&groupId=com.example&artifactId=starter&packageName=com.example.starter`

Copy only `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/`, `.gitattributes`, `.gitignore`. In `pom.xml`, remove the empty `name`, `description`, `url`, `licenses`, `developers` and `scm` elements. In `.gitignore`, remove the `HELP.md` line (`.idea` and `target/` are already there).

Create `Application.java`: `@SpringBootApplication public class Application` with the standard `main`.

- [ ] **Step 2: Write the failing test**

```java
@WebMvcTest(HelloController.class) // org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
class HelloControllerTest {

	@Autowired
	MockMvc mockMvc;

	@Test
	void helloReturnsGreeting() throws Exception {
		mockMvc.perform(get("/hello"))
			.andExpect(status().isOk())
			.andExpect(content().json("{\"message\":\"Hello, World!\"}", JsonCompareMode.STRICT));
	}
}
```

- [ ] **Step 3: Run it to verify it fails**

Run: `./mvnw test`
Expected: FAIL, compilation error because `HelloController` does not exist.

- [ ] **Step 4: Implement `HelloController`**

`@RestController` with `@GetMapping("/hello") Greeting hello()`, where `Greeting` is a nested `record Greeting(String message)`.

- [ ] **Step 5: Run tests**

Run: `./mvnw test`
Expected: `Tests run: 1, Failures: 0, Errors: 0`, `BUILD SUCCESS`.

- [ ] **Step 6: Check the running app**

Start `./mvnw spring-boot:run` in the background, then `curl -s http://localhost:8080/hello`.
Expected: `{"message":"Hello, World!"}`. Stop the process you started.

- [ ] **Step 7: Write `README.md`**

Requirements (Java 25), `./mvnw test`, `./mvnw spring-boot:run`, the curl call above.

- [ ] **Step 8: Commit**

```bash
git add pom.xml mvnw mvnw.cmd .mvn .gitattributes .gitignore README.md src docs/superpowers/plans
git commit -m "feat: add Spring Boot starter with hello endpoint"
```
