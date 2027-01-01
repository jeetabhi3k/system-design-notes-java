# System Design & Java LLD Notes

Practical **Low-Level Design (LLD)** code in **Java 21** and **High-Level Design (HLD)** architecture notes built while preparing for Software Development Engineer (SDE) fresher roles.

## Contents

### Low-Level Design (Runnable Java 21)
- [`lld/LRUCache.java`](lld/LRUCache.java) — `O(1)` Least Recently Used cache using `HashMap` + Doubly Linked List
- [`lld/TokenBucketRateLimiter.java`](lld/TokenBucketRateLimiter.java) — Thread-safe in-memory Token Bucket rate limiter

Run any example with pure JDK 21:
```bash
javac -d out lld/LRUCache.java && java -cp out LRUCache
javac -d out lld/TokenBucketRateLimiter.java && java -cp out TokenBucketRateLimiter
```

### High-Level Design Notes (With Diagrams)
- [`hld/url-shortener.md`](hld/url-shortener.md) — Base62 encoding, DB schema, read/write path, caching & hot keys
- [`hld/notification-service.md`](hld/notification-service.md) — Async queue pattern, retries, idempotency & dead-letter handling

## Core Concepts Checklist
- [x] Layered backend architecture (`Controller → Service → Repository`)
- [x] Relational schema design, normalization & composite indexing
- [x] Stateless auth with JWT + Role-Based Access Control (RBAC)
- [x] Pagination, DTO validation & centralized error handling
- [x] Caching (`LRU`) & Rate Limiting (`Token Bucket`)
- [ ] Message queues, circuit breakers & distributed tracing *(next to learn)*

## License
MIT
