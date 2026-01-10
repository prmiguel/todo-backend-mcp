package mcp.backend.todo.spring_ai.client;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class TodoClientConfig {

    @Bean
    public RestClient todoRestClient(RestClient.Builder builder) {
        return builder.baseUrl("https://csharp-todo-backend.azurewebsites.net").build();
    }
}
