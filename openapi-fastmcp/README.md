# Todo Backend MCP Server (FastMCP)

This is an MCP (Model Context Protocol) server generated from the OpenAPI specification using FastMCP.

## Installation

1. Install the required dependencies:

```bash
pip install -r requirements.txt
```

## Usage

Run the MCP server:

```bash
python server.py
```

The server will:
- Load the OpenAPI specification from `openapi.yaml`
- Extract the base URL from the spec (`https://csharp-todo-backend.azurewebsites.net`)
- Create MCP tools for each API endpoint:
  - `getTodos` - Get all todos
  - `createTodo` - Create a new todo
  - `updateTodo` - Update a todo by ID
  - `deleteTodo` - Delete a todo by ID

## API Endpoints

The server exposes the following operations as MCP tools:

- **GET /api/v1/todo** - Retrieve all todo items
- **POST /api/v1/todo** - Create a new todo item
- **PATCH /api/v1/todo/{id}** - Update a todo item
- **DELETE /api/v1/todo/{id}** - Delete a todo item

## Configuration

The server automatically uses the base URL specified in the `openapi.yaml` file. To change the API endpoint, modify the `servers` section in `openapi.yaml`.
