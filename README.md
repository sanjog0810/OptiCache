OptiCache API: High-Performance Inventory Management
OptiCache API is a high-performance RESTful service built with Spring Boot to benchmark and demonstrate advanced database optimization techniques. It leverages Redis for caching and strategic PostgreSQL indexing to achieve over a 30x improvement in query response times, all within a containerized Docker environment.

This project serves as a blueprint for building scalable, resilient, and production-ready microservices that can handle high-concurrency scenarios with exceptional performance.

✨ Key Features
⚡ High-Speed Caching: Integrated Redis with Spring Cache (@Cacheable, @CachePut, @CacheEvict) to dramatically reduce database load and deliver sub-millisecond response times for frequent read operations.

🚀 Database Optimization: Accelerated PostgreSQL query speeds by applying strategic database indexing on key columns, ensuring fast data retrieval even with large datasets.

🛡️ Concurrency-Safe Operations: Implemented Optimistic Locking (@Version) and automatic Retry Mechanisms (@Retryable) to handle race conditions and prevent data corruption during simultaneous stock updates.

🔄 Data Consistency: Employed robust cache eviction strategies to ensure data integrity and consistency between the Redis cache and the PostgreSQL database.

🐳 Containerized Environment: Utilized Docker and Docker Compose to containerize PostgreSQL and Redis, creating a consistent, portable, and reproducible development environment with a single command.

📚 Interactive API Documentation: Pre-configured Swagger UI (Springdoc OpenAPI) allows for easy exploration, testing, and understanding of all available endpoints directly from the browser.

🔧 Clean & Scalable Architecture: Follows industry best practices with a clear separation of concerns (Controller, Service, Repository layers) and uses the Data Transfer Object (DTO) pattern.

🛠️ Tech Stack
Framework: Spring Boot

Language: Java 17+

Database: PostgreSQL

Caching: Redis

Containerization: Docker, Docker Compose

Data Access: Spring Data JPA / Hibernate

API Documentation: Springdoc OpenAPI (Swagger UI)

Build Tool: Maven / Gradle
