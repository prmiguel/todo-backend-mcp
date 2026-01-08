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

if __name__ == "__main__":
    mcp.run()
