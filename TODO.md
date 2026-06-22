# ToDo Backend MCP
Implement MCP Server with different technologies/tools to interact with Todo-Backend service.

## Implementation Status

| # | Framework/Tool | Description | Difficulty | Done |
|---|----------------|-------------|------------|-----|
| 1 | FastMCP (Python) | MCP server automatically generated from OpenAPI specification using FastMCP. Loads local YAML spec and creates MCP tools for all API endpoints. | Easy | [x] |
| 2 | Spring AI (Java) | Manual implementation using Spring AI MCP starter with RestClient. Requires Java, Spring, and Maven knowledge. | Medium | [x] |
| 3 | MCP Java SDK (Official) | Pure Java implementation using the official MCP Java SDK. No Spring dependency required. Java 17+. | Medium | [ ] |
| 4 | Declarative MCP Java | Lightweight Java SDK with simpler annotations. Works without Spring framework. | Easy | [ ] |
| 5 | TypeScript/Node.js | Build MCP servers using the official `@modelcontextprotocol/server` SDK. Uses Zod for schema validation. | Easy | [ ] |
| 6 | Go | Build MCP servers using `mcp-go` community library or official `go-sdk`. Compiles to single binary with low memory overhead. | Medium | [ ] |
| 7 | C#/.NET | Build MCP servers using the official .NET SDK from modelcontextprotocol. | Medium | [ ] |

## References
- [OpenAPI 🤝 FastMCP](https://gofastmcp.com/integrations/openapi)
- [Spring AI](https://spring.io/projects/spring-ai)
- [MCP Java SDK](https://github.com/modelcontextprotocol/java-sdk)
- [MCP TypeScript SDK](https://github.com/modelcontextprotocol/typescript-sdk)
- [MCP Go SDK](https://github.com/modelcontextprotocol/go-sdk)
- [MCP .NET SDK](https://github.com/modelcontextprotocol/dotnet-sdk)
