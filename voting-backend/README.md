# Voting Backend

Backend for a mobile voting application with a separate admin panel.

## Stack

- Kotlin
- Spring Boot
- PostgreSQL
- Spring Security
- JWT
- Flyway
- Docker Compose

## Run locally

```bash
cp .env.example .env
docker compose up --build
```

Backend will be available at:

```text
http://localhost:8080
```

Health check:

```bash
curl http://localhost:8080/actuator/health
```

Default admin from `.env`:

```text
email: admin@example.com
password: change-me-admin-password
```

Environment variables live in `.env`. Before deployment, change at least:

```text
POSTGRES_PASSWORD
JWT_SECRET
ADMIN_EMAIL
ADMIN_PASSWORD
CORS_ALLOWED_ORIGINS
```

## Auth examples

Register user:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"user@example.com","password":"user12345","fullName":"Test User"}'
```

Login admin:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@example.com","password":"change-me-admin-password"}'
```

Refresh token:

```bash
curl -X POST http://localhost:8080/api/auth/refresh \
  -H "Content-Type: application/json" \
  -d '{"refreshToken":"paste_refresh_token_here"}'
```

Logout:

```bash
curl -X POST http://localhost:8080/api/auth/logout \
  -H "Content-Type: application/json" \
  -d '{"refreshToken":"paste_refresh_token_here"}'
```

Use token:

```bash
TOKEN="paste_access_token_here"
```

Create poll:

```bash
curl -X POST http://localhost:8080/api/admin/polls \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "title":"Choose group leader",
    "description":"Student voting",
    "type":"SINGLE_CHOICE",
    "startsAt":"2026-01-01T00:00:00Z",
    "endsAt":"2027-01-01T00:00:00Z",
    "options":["Ivanov","Petrov","Sidorov"]
  }'
```

Start poll:

```bash
curl -X POST http://localhost:8080/api/admin/polls/1/start \
  -H "Authorization: Bearer $TOKEN"
```

List active polls:

```bash
curl http://localhost:8080/api/polls \
  -H "Authorization: Bearer $TOKEN"
```

Vote:

```bash
curl -X POST http://localhost:8080/api/polls/1/vote \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json" \
  -d '{"optionIds":[1]}'
```

Results:

```bash
curl http://localhost:8080/api/polls/1/results \
  -H "Authorization: Bearer $TOKEN"
```

## Main API

```text
POST /api/auth/register
POST /api/auth/login
POST /api/auth/refresh
POST /api/auth/logout
GET  /api/auth/me

GET  /api/admin/dashboard
GET  /api/polls
GET  /api/polls/{id}
POST /api/polls/{id}/vote
GET  /api/polls/{id}/results

GET  /api/admin/polls
POST /api/admin/polls
PUT  /api/admin/polls/{id}
POST /api/admin/polls/{id}/start
POST /api/admin/polls/{id}/finish
POST /api/admin/polls/{id}/archive
GET  /api/admin/polls/{id}/results

GET  /api/admin/users
POST /api/admin/users/{id}/block
POST /api/admin/users/{id}/unblock
```

## VPS deployment idea

1. Copy this folder to a VPS.
2. Create `.env` from `.env.example` and fill in real secrets.
3. Run:

```bash
docker compose up -d --build
```

4. Put Nginx in front of port 8080 and enable HTTPS.
5. Keep PostgreSQL closed to the public internet unless you explicitly need remote access.
