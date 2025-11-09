# Dockerfile for Backup Utility Application
# Using Eclipse Temurin (recommended replacement for OpenJDK)
FROM eclipse-temurin:17-jdk

# Set working directory
WORKDIR /app

# Install necessary tools (Debian-based, uses apt-get)
RUN apt-get update && apt-get install -y --no-install-recommends \
    && rm -rf /var/lib/apt/lists/*

# Create data directories for backup
RUN mkdir -p /data/source /data/backup

# Copy source files
COPY src/ ./src/

# Compile Java application
RUN javac -encoding UTF-8 -cp src src/SimpleServer.java

# Expose port
EXPOSE 8080

# Set environment variables for backup paths (Linux paths in container)
ENV SOURCE_PATH=/data/source
ENV BACKUP_PATH=/data/backup

# Run the application
CMD ["java", "-cp", "src", "SimpleServer"]
