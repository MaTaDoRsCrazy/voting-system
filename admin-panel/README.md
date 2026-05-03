# Voting Admin Panel

React + TypeScript admin panel for the voting backend.

## Run

```bash
copy .env.example .env
cmd /c npm install
cmd /c npm run dev
```

By default, the app expects the backend at:

```text
http://localhost:8080
```

## Docker

```bash
docker build -t voting-admin-panel .
docker run --rm -p 3000:80 voting-admin-panel
```
