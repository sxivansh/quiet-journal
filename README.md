# Quiet Journal

A private journal: Spring Boot 4 REST API, MongoDB, and a small web page served by the same app.

## Features
- Create an account and sign in (HTTP Basic over HTTPS, passwords stored as BCrypt hashes)
- Write, search, tag by mood and delete entries, with autosave
- Each user can only reach their own entries
- Input limits and validation

## API
| Method | Path | Login |
|---|---|---|
| POST | /api/users | no |
| GET | /api/users/me | yes |
| GET, POST | /api/entries | yes |
| PUT, DELETE | /api/entries/{id} | yes |
| GET | /api/health-check | no |

## Run locally
Needs Java 17+, Maven and MongoDB on localhost.

    mvn spring-boot:run

Then open http://localhost:8080. To use another database, set `MONGODB_URI`.

## Deploy
The included `Dockerfile` works on any container host. Set `MONGODB_URI` in the host's settings. Never commit it.

## Known limits
A demo project: no login rate limiting and no password reset.
