# HLD Note: Async Notification Service

## Goal
Decouple core business APIs (e.g., Order Placed, Password Reset) from slow email/SMS/push delivery so user requests stay fast and resilient.

## Architecture

```mermaid
flowchart LR
    OrderSvc["Order / Auth Service"] --> Broker["Message Queue (e.g., Kafka / RabbitMQ)"]
    Broker --> Worker["Notification Worker"]
    Worker --> Provider["Email / SMS Provider"]
    Worker --> DLQ["Dead-Letter Queue (After Retries)"]
```

## Key Concepts
- **Idempotency Key:** Prevent sending duplicate emails if a message is retried (`(event_id, channel)` unique constraint).
- **Retry with Exponential Backoff:** Handle temporary provider timeouts without overwhelming external APIs.
- **Dead-Letter Queue (DLQ):** Route permanently failing messages for inspection and manual replay.
- **Graceful Degradation:** Order confirmation still succeeds even if email delivery is delayed.
