# Gestion des etudiants

API REST Spring Boot pour gerer les etudiants avec PostgreSQL.

Lancement avec Docker Compose : `docker compose up --build -d`. API sur http://localhost:8080/api/etudiants ; sante sur http://localhost:8080/actuator/health.
![CI](https://github.com/yassinekharmiz/gestion-etudiants/actions/workflows/ci.yml/badge.svg)
Routes : GET/POST `/api/etudiants`, GET/PUT/DELETE `/api/etudiants/{id}`.
