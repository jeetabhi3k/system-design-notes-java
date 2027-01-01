# HLD Note: URL Shortener

## Functional Requirements
- `POST /api/urls` → returns a short code (e.g., `abc123`) for a long URL (optional expiry).
- `GET /{code}` → `302 Found` redirect to the original URL.

## Architecture

```mermaid
flowchart LR
    Client["Client"] --> Gateway["API Gateway / Rate Limiter"]
    Gateway --> App["Shortener Service (Stateless)"]
    App --> Cache["Redis Cache (Hot Codes)"]
    App --> DB[("MySQL / PostgreSQL")]
```

## Key Design Decisions
- **Schema:** `urls(id BIGINT PK, short_code VARCHAR(10) UNIQUE, long_url TEXT, expires_at TIMESTAMP, created_at TIMESTAMP)`
- **Code Generation:** Auto-increment/Snowflake ID encoded in **Base62** (`0-9a-zA-Z`) → 7 chars covers `62^7 ≈ 3.5 trillion` URLs.
- **Read-Heavy Optimization:** Redirects vastly outnumber creates → cache hot `short_code → long_url` entries with TTL.
- **Abuse Prevention:** Rate limit `POST /api/urls` per IP/API key and validate URL scheme (`http`/`https` only).
- **HTTP Status:** `302` lets analytics count clicks; `301` caches aggressively on client browsers.
