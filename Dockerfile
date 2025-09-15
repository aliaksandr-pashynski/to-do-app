FROM gradle:jdk21-corretto as builder

WORKDIR /app
COPY . .

RUN gradle dependencies --no-daemon
RUN gradle bootJar --no-daemon

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=builder /app/build/libs/*.jar app.jar

# Create a non-root user for security
RUN addgroup -S spring && adduser -S spring -G spring \
    && chown -R spring:spring /app
USER spring


# Set JVM options
ENV JAVA_OPTS="-Xmx512m -Xms256m"

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]