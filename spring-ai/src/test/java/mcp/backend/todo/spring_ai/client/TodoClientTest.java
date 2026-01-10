package mcp.backend.todo.spring_ai.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import mcp.backend.todo.spring_ai.client.model.CreateTodoRequest;
import mcp.backend.todo.spring_ai.client.model.Todo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.RestClientTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@RestClientTest(TodoClient.class)
@Import(TodoClientConfig.class)
class TodoClientTest {

    @Autowired
    TodoClient todoClient;

    @Autowired
    MockRestServiceServer server;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void shouldFindAllTodos() throws JsonProcessingException {
        // given
        Todo todo = new Todo("1", "Test Todo", 1, false);
        server.expect(requestTo("https://csharp-todo-backend.azurewebsites.net/api/v1/todo"))
                .andRespond(withSuccess(objectMapper.writeValueAsString(List.of(todo)), MediaType.APPLICATION_JSON));

        // when
        List<Todo> todos = todoClient.findAll();

        // then
        assertThat(todos).hasSize(1);
        assertThat(todos.get(0).title()).isEqualTo("Test Todo");
    }

    @Test
    void shouldCreateTodo() throws JsonProcessingException {
        // given
        CreateTodoRequest request = new CreateTodoRequest("New Todo", 2, false);
        Todo createdTodo = new Todo("2", "New Todo", 2, false);

        server.expect(requestTo("https://csharp-todo-backend.azurewebsites.net/api/v1/todo"))
                .andRespond(withSuccess(objectMapper.writeValueAsString(createdTodo), MediaType.APPLICATION_JSON));

        // when
        Todo todo = todoClient.create(request);

        // then
        assertThat(todo.id()).isEqualTo("2");
        assertThat(todo.title()).isEqualTo("New Todo");
    }
}
