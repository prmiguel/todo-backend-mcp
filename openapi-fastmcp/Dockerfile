FROM python:3.12-slim

WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends \
    && rm -rf /var/lib/apt/lists/*

COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

COPY server.py .
COPY openapi.yaml .

ENV PYTHONUNBUFFERED=1

ENTRYPOINT ["fastmcp", "run", "server.py"]
CMD ["--transport", "stdio"]
