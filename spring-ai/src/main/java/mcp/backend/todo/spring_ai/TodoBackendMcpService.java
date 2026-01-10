package mcp.backend.todo.spring_ai;

import mcp.backend.todo.spring_ai.client.TodoClient;
import mcp.backend.todo.spring_ai.client.model.CreateTodoRequest;
import mcp.backend.todo.spring_ai.client.model.Todo;
import mcp.backend.todo.spring_ai.client.model.UpdateTodoRequest;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoBackendMcpService {

    private final TodoClient todoClient;

    public TodoBackendMcpService(TodoClient todoClient) {
        this.todoClient = todoClient;
    }

    @Tool(name = "listTodos", description = "List all todo items")
    public List<Todo> listTodos() {
        return todoClient.findAll();
    }

    @Tool(name = "createTodo", description = "Create a new todo item")
    public Todo createTodo(@McpToolParam String title,
                           @McpToolParam(required = false) Integer order,
                           @McpToolParam(required = false) Boolean completed) {
        return todoClient.create(new CreateTodoRequest(title, order, completed));
    }

    @Tool(name = "updateTodo", description = "Update an existing todo item")
    public Todo updateTodo(@McpToolParam String id,
                           @McpToolParam(required = false) String title,
                           @McpToolParam(required = false) Integer order,
                           @McpToolParam(required = false) Boolean completed) {
        return todoClient.update(id, new UpdateTodoRequest(title, order, completed));
    }

    @Tool(name = "deleteTodo", description = "Delete a todo item by ID")
    public void deleteTodo(@McpToolParam String id) {
        todoClient.delete(id);
    }
}
