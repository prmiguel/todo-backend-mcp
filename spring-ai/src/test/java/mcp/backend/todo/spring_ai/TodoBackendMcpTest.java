package mcp.backend.todo.spring_ai;

import mcp.backend.todo.spring_ai.client.TodoClient;
import mcp.backend.todo.spring_ai.client.model.CreateTodoRequest;
import mcp.backend.todo.spring_ai.client.model.Todo;
import mcp.backend.todo.spring_ai.client.model.UpdateTodoRequest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TodoBackendMcpTest {

    @Mock
    TodoClient todoClient;

    @InjectMocks
    TodoBackendMcpService todoBackendMcp;

    @Test
    void shouldListTodos() {
        // given
        Todo todo = new Todo("1", "Test", 1, false);
        when(todoClient.findAll()).thenReturn(List.of(todo));

        // when
        List<Todo> result = todoBackendMcp.listTodos();

        // then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).title()).isEqualTo("Test");
        verify(todoClient).findAll();
    }

    @Test
    void shouldCreateTodo() {
        // given
        Todo todo = new Todo("1", "New Todo", 2, false);
        when(todoClient.create(any(CreateTodoRequest.class))).thenReturn(todo);

        // when
        Todo result = todoBackendMcp.createTodo("New Todo", 2, false);

        // then
        assertThat(result.title()).isEqualTo("New Todo");
        verify(todoClient).create(any(CreateTodoRequest.class));
    }

    @Test
    void shouldUpdateTodo() {
        // given
        Todo todo = new Todo("1", "Updated", 1, true);
        when(todoClient.update(eq("1"), any(UpdateTodoRequest.class))).thenReturn(todo);

        // when
        Todo result = todoBackendMcp.updateTodo("1", "Updated", 1, true);

        // then
        assertThat(result.completed()).isTrue();
        verify(todoClient).update(eq("1"), any(UpdateTodoRequest.class));
    }

    @Test
    void shouldDeleteTodo() {
        // when
        todoBackendMcp.deleteTodo("1");

        // then
        verify(todoClient).delete("1");
    }
}
