# --- Stage 1: The Build Stage ---
FROM eclipse-temurin:17-jdk-focal AS builder
WORKDIR /app

# Copy the wrapper files (from the root context)
COPY .mvn/ .mvn
COPY mvnw mvnw.cmd ./

# --- FIXED SECTION ---
# Copy ALL pom.xml files first
# This allows Maven to resolve the parent-child relationship
COPY pom.xml .
COPY kafka-producer/pom.xml ./kafka-producer/
COPY kafka-consumer/pom.xml ./kafka-consumer/

# Download all dependencies for the entire project
RUN ./mvnw dependency:go-offline
# --- END FIXED SECTION ---

# Now, copy the source code for THIS module
COPY kafka-consumer/src ./kafka-consumer/src

# Build ONLY the consumer module
# -pl (project list) selects the consumer
# -am (also make) builds its dependencies (like the parent)
RUN ./mvnw package -DskipTests -pl kafka-consumer -am

# --- Stage 2: The Final Image Stage ---
FROM eclipse-temurin:17-jre-focal
WORKDIR /app

# Copy the built JAR from the correct module's target directory
COPY --from=builder /app/kafka-consumer/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]