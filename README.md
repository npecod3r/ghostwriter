# Ghostwriter

**A searchable journal for architecture decisions.** Record why a team chose a design, see its history, and connect decisions that shaped the system.

## Run

Requires Docker. From this directory run `docker compose up --build`; open `http://localhost:5173`.

The API listens on `http://localhost:8082/api/decisions`. Create a decision with a title, context, decision, consequences and status. Browse the seeded architecture story, update decisions and link related records.

## First milestone

Decision records with stable identifiers, revisions, status and timestamps; relationship links; searchable timeline; React UI with seeded sample data; PostgreSQL and Flyway persistence.

## Architecture

```mermaid
flowchart LR
  Browser[React + TypeScript] --> API[Spring Boot REST]
  API --> DB[(PostgreSQL)]
  API --> ADR[ADR history and links]
```

## Stack

Java 21 · Spring Boot · PostgreSQL · Flyway · React · TypeScript · Vite · Docker Compose
