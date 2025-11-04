# Student Service Starter

This starter includes:
- Spring Boot CRUD and Postgres config
- Kafka/Cassandra placeholders (ready to enable later)
- Docker Compose for Postgres, Kafka (Redpanda), Cassandra

## Quick start
```bash
docker compose up -d
mvn -DskipTests package
java -jar target/student-service-0.0.1-SNAPSHOT.jar
```
