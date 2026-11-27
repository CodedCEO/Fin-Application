# Start with a base image containing Java 17 runtime
FROM eclipse-temurin:17-jre

# 3. Install curl so the docker-compose healthcheck can call /actuator/health
RUN apt-get update && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/*

# Add the application's jar to the image
COPY target/card-0.0.1-SNAPSHOT.jar card-0.0.1-SNAPSHOT.jar

# execute the application
ENTRYPOINT ["java", "-jar", "card-0.0.1-SNAPSHOT.jar"]