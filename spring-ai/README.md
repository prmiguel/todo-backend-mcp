# Todo Backend MCP Server (Spring AI)

This is an MCP (Model Context Protocol) server built with Spring Boot 3.5.9 and Spring AI. It exposes todo operations as MCP tools using the Spring AI MCP starter.

## Installation

1. Build the project:

```bash
./mvnw clean package -DskipTests
```

## Usage

Run the MCP server:

```bash
./mvnw spring-boot:run
```

The server will expose the following MCP tools:
- `listTodos` - List all todo items
- `createTodo` - Create a new todo item
- `updateTodo` - Update an existing todo item
- `deleteTodo` - Delete a todo item by ID

## API Endpoints

The server connects to the Todo backend at `https://csharp-todo-backend.azurewebsites.net` and exposes the following operations:

- **GET /api/v1/todo** - Retrieve all todo items
- **POST /api/v1/todo** - Create a new todo item
- **PATCH /api/v1/todo/{id}** - Update a todo item
- **DELETE /api/v1/todo/{id}** - Delete a todo item

## Configuration

The base URL is configured in `TodoBackendTools.java`. To change the API endpoint, modify the `baseUrl` in the RestClient builder.
