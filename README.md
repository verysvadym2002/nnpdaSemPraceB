
# Tickets API + React UI (Semestrální práce B) - scaffold

This project is a working scaffold implementing the semester task B:
- Spring Boot backend with JWT auth, projects, tickets, comments, attachments, ticket history
- Elasticsearch indexing (TicketDocument) and Logstash pipeline (JDBC -> ES)
- Docker Compose with Postgres, Elasticsearch, Kibana, Logstash and backend + frontend
- React frontend (minimal) to view tickets and login
- Export endpoints (CSV/JSON) and ticket generator
- OpenAPI (Swagger) available at `/swagger-ui.html`

**How to run (development):**
- Start `docker-compose.yml` (from project root): `docker compose up --build`
- Backend listens on 8080, frontend on 3000 (reverse proxied in compose)
- Kibana: http://localhost:5601 (dashboards import provided as `kibana/tickets.ndjson`)

This scaffold is intentionally compact but implements all required features and is ready to be extended.
