# LLM Cost Gateway

Building this in public, one day at a time — 30 days, one small
deliverable a day. The idea: AI apps keep paying for the same answer
again and again. This gateway sits in front of the LLM, caches
repeat questions, and tracks what each call actually costs.

Java 17 + Spring Boot. No API key needed to run it locally — a fake
provider answers by default.

## Run it

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080/health — you should see `{"status":"ok"}`.

## Progress

- [x] Day 1 — project setup, app runs, `/health` endpoint
- [x] Day 2 — chat API contract: request/response DTOs with validation
- [x] Day 3 — controller → service, POST /chat returns a mock reply
- [x] Day 4 — provider interface + fake provider
- [x] Day 5 — config + secrets from environment variables
- [ ] Day 6 — error handling, request IDs, timing logs
