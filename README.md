# LLM Cost Gateway

Building this in public, one day at a time — 30 days, one small
deliverable a day. The idea: AI apps keep paying for the same answer
again and again. This gateway will sit in front of the LLM, cache
repeat questions, and track what each call actually costs.

Java 17 + Spring Boot. No API key needed to run it locally.

## Run it

```bash
./mvnw spring-boot:run
```

Then open http://localhost:8080/health — you should see `{"status":"ok"}`.

## Progress

- [x] Day 1 — project setup, app runs, `/health` endpoint
- [x] Day 2 — chat API contract: request/response DTOs with validation
- [x] Day 3 — controller → service, POST /chat returns a mock reply
- [ ] Day 4 — hide the model behind a provider interface
