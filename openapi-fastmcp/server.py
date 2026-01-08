import yaml
import httpx
from pathlib import Path
from fastmcp import FastMCP

SCRIPT_DIR = Path(__file__).parent
openapi_file = SCRIPT_DIR / "openapi.yaml"

with open(openapi_file, "r") as f:
    openapi_spec = yaml.safe_load(f)

base_url = openapi_spec["servers"][0]["url"]

client = httpx.AsyncClient(base_url=base_url)

mcp = FastMCP.from_openapi(
    openapi_spec=openapi_spec,
    client=client,
    name="Todo Backend API Server"
)

# Add resource to expose the OpenAPI YAML file
@mcp.resource("openapi://spec")
async def get_openapi_spec() -> str:
    """Get the OpenAPI specification YAML content."""
    with open(openapi_file, "r") as f:
        return f.read()

# Add prompts for formatting todo results
@mcp.prompt()
def format_todos_as_table() -> str:
    """Format todo list results as a table with columns: ID, Title, Completed, Order."""
    return """When displaying todo items, format them as a markdown table with the following columns:
- ID: The unique identifier (UUID)
- Title: The todo item title
- Completed: Whether the todo is completed (✓ or ✗)
- Order: The order/position number

Example format:
| ID | Title | Completed | Order |
|---|---|---|---|
| abc-123 | Buy groceries | ✓ | 1 |
| def-456 | Write report | ✗ | 2 |"""

@mcp.prompt()
def format_todos_as_checklist() -> str:
    """Format todo list results as a checklist with checkboxes."""
    return """When displaying todo items, format them as a markdown checklist where:
- Completed todos use [x] checkbox
- Incomplete todos use [ ] checkbox
- Include the title and optionally the ID in parentheses

Example format:
- [x] Buy groceries (abc-123)
- [ ] Write report (def-456)
- [x] Call dentist (ghi-789)"""

if __name__ == "__main__":
    mcp.run()
