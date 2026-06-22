# AGENTS.md - Developer Guide for This Project

## Project Overview

This is a Spring Boot 3.5.9 application with Java 17 that provides an MCP (Model Context Protocol) server for a Todo backend. It uses the Spring AI MCP starter to expose todo operations as tools.

## Build & Run Commands

```bash
# Build the project
./mvnw clean package -DskipTests

# Run the application
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=TodoBackendMcpTest

# Run a single test method
./mvnw test -Dtest=TodoBackendMcpTest#shouldListTodos

# Run tests with verbose output
./mvnw test -Dsurefire.useFile=false

# Skip tests (for build)
./mvnw clean install -DskipTests
```

## Code Style Guidelines

### General Conventions

- **Language**: Java 17+ (use records, switch expressions, `var` where appropriate)
- **Framework**: Spring Boot 3.5.x with Spring AI
- **Build Tool**: Maven (use `./mvnw` wrapper)

### Naming Conventions

- **Classes**: PascalCase (e.g., `TodoBackendTools`, `TodoClient`)
- **Methods**: camelCase (e.g., `listTodos()`, `createTodo()`)
- **Variables**: camelCase (e.g., `restClient`, `todoClient`)
- **Packages**: lowercase, hierarchical (e.g., `mcp.backend.todo.spring_ai.client.model`)
- **Constants**: UPPER_SNAKE_CASE (e.g., `BASE_URL`)

### Code Style

- **Indentation**: 4 spaces (no tabs)
- **Line length**: Soft limit 120 characters
- **Braces**: K&R style (opening brace on same line)
- **Records**: Use Java records for simple DTOs (see `Todo.java`)
- **Constructors**: Use dependency injection via constructor (not field injection)

### Imports

- **Order**: Static imports first, then alphabetical groups:
  1. `java.*` packages
  2. `javax.*` packages  
  3. Third-party (`org.*`, `com.*`)
  4. Internal project packages
- **Wildcards**: Avoid unless importing >5 classes from same package

### Types & Generics

- Use `List<T>` instead of raw `List`
- Use `ParameterizedTypeReference` for generic REST responses with RestClient
- Prefer `RestClient` over `RestTemplate` (modern Spring)

### Error Handling

- Use `retrieve().onStatus()` for handling HTTP errors
- Let exceptions propagate with meaningful messages
- Use SLF4J logging: `Logger log = LoggerFactory.getLogger(ClassName.class)`

### Annotations

- `@Component` / `@Service`: For Spring-managed beans
- `@McpTool`: For MCP tool methods (with `name` and `description`)
- `@McpToolParam`: For MCP tool parameters (use `required = false` for optional params)
- `@Test`: JUnit 5 test methods

### Testing

- Use JUnit 5 with Mockito
- Use `@ExtendWith(MockitoExtension.class)` for Mockito support
- Use AssertJ for assertions (`assertThat(...)`)
- Follow Given-When-Then structure with comments
- Test naming: `should<ExpectedBehavior>` (e.g., `shouldListTodos`)

### REST Client

- Use `RestClient` (Spring's modern HTTP client)
- Base URL should be configurable via `application.properties`
- Use `.retrieve().body(Class)` for simple responses
- Use `.retrieve().toBodilessEntity()` for operations without response body

### File Structure

```
src/
├── main/
│   ├── java/mcp/backend/todo/spring_ai/
│   │   ├── [Service classes - root package]
│   │   ├── client/
│   │   │   ├── [Client classes]
│   │   │   └── model/
│   │   │       [DTOs/Records]
│   │   └── [Other components]
│   └── resources/
│       └── application.properties
└── test/
    └── java/mcp/backend/todo/spring_ai/
        [Test classes - mirror main package structure]
```

### Configuration

- Use `application.properties` for configuration
- External URLs should be configurable (not hardcoded in production code)

### Comments

- No comments unless explaining non-obvious business logic
- Javadoc only for public API documentation
- Test comments: Use `// given`, `// when`, `// then` structure
