# Kafka Internals DevOps Lab

Hands-on project to learn Kafka internals using Docker.

## What this initializes

- A local Kafka stack with Docker Compose (KRaft mode, no ZooKeeper)
- A Spring Boot Kafka app in `src/spring-app`
- Helper scripts for topic/bootstrap workflow
- A roadmap for Kafka internals in `docs/`

## Project structure

```text
kafka-ai/
  docker-compose.yml
  Dockerfile.spring
  src/
    spring-app/
      pom.xml
      src/
        main/
          java/
          resources/
  docker/
    kafka/
      server.properties
  scripts/
    init-topics.sh
  docs/
    kafka-internals-roadmap.md
```

## Quick start

1. Start infrastructure:
   ```bash
   docker compose up -d kafka kafka-ui
   ```
2. Verify broker is healthy:
   ```bash
   docker compose ps
   ```
3. Initialize a topic:
   ```bash
   ./scripts/init-topics.sh
   ```
4. Build and run app container:
   ```bash
   docker compose up --build app
   ```

Kafka UI will be available at [http://localhost:8080](http://localhost:8080).

## Next steps

- Add domain-specific producer logic in `src/spring-app/src/main/java/`
- Add consumer group logic in `src/spring-app/src/main/java/`
- Experiment with partitioning, replication, retention, and rebalancing
- Track your internals experiments in `docs/kafka-internals-roadmap.md`
