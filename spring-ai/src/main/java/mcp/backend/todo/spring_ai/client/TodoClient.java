package mcp.backend.todo.spring_ai.client;

import mcp.backend.todo.spring_ai.client.model.CreateTodoRequest;
import mcp.backend.todo.spring_ai.client.model.Todo;
import mcp.backend.todo.spring_ai.client.model.UpdateTodoRequest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class TodoClient {

    private final RestClient restClient;

    public TodoClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Todo> findAll() {
        return restClient.get()
                .uri("/api/v1/todo")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    public Todo create(CreateTodoRequest request) {
        return restClient.post()
                .uri("/api/v1/todo")
                .body(request)
                .retrieve()
                .body(Todo.class);
    }

    public Todo update(String id, UpdateTodoRequest request) {
        return restClient.patch()
                .uri("/api/v1/todo/{id}", id)
                .body(request)
                .retrieve()
                .body(Todo.class);
    }

    public void delete(String id) {
        restClient.delete()
                .uri("/api/v1/todo/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
