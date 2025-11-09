# Docker Setup for Backup Utility

This guide explains how to run the Backup Utility application using Docker.

## Prerequisites

- Docker Desktop installed (for Windows/Mac) or Docker Engine (for Linux)
- Docker Compose (usually included with Docker Desktop)

## Quick Start

### Option 1: Using Docker Compose (Recommended)

1. **Create data directories** (if they don't exist):
   ```bash
   mkdir -p data/source data/backup
   ```

2. **Build and run the container**:
   ```bash
   docker-compose up --build
   ```

3. **Access the application**:
   Open your browser and go to: `http://localhost:8080`

4. **Stop the container**:
   ```bash
   docker-compose down
   ```

### Option 2: Using Docker Commands

1. **Build the Docker image**:
   ```bash
   docker build -t backup-utility .
   ```

2. **Create data directories**:
   ```bash
   mkdir -p data/source data/backup
   ```

3. **Run the container**:
   ```bash
   docker run -d \
     --name backup-utility \
     -p 8080:8080 \
     -v ./data/source:/data/source \
     -v ./data/backup:/data/backup \
     -e SOURCE_PATH=/data/source \
     -e BACKUP_PATH=/data/backup \
     backup-utility
   ```

4. **View logs**:
   ```bash
   docker logs -f backup-utility
   ```

5. **Stop the container**:
   ```bash
   docker stop backup-utility
   docker rm backup-utility
   ```

## Configuration

### Environment Variables

You can customize the backup paths using environment variables:

- `SOURCE_PATH`: Source directory path (default: `/data/source` in container)
- `BACKUP_PATH`: Backup directory path (default: `/data/backup` in container)

### Volume Mounts

The application uses volume mounts to persist data:

- `./data/source:/data/source` - Maps your local source directory to container
- `./data/backup:/data/backup` - Maps your local backup directory to container

**Important**: Modify the paths in `docker-compose.yml` to match your local directory structure.

For example, if your source files are in `C:\MyFiles\source`:
```yaml
volumes:
  - C:/MyFiles/source:/data/source
  - C:/MyFiles/backup:/data/backup
```

## Docker Commands Reference

### Build Image
```bash
docker build -t backup-utility .
```

### Run Container
```bash
docker run -d -p 8080:8080 --name backup-utility backup-utility
```

### View Logs
```bash
docker logs backup-utility
docker logs -f backup-utility  # Follow logs
```

### Stop Container
```bash
docker stop backup-utility
```

### Remove Container
```bash
docker rm backup-utility
```

### Remove Image
```bash
docker rmi backup-utility
```

### Execute Commands in Container
```bash
docker exec -it backup-utility /bin/bash
```

## Troubleshooting

### Port Already in Use

If port 8080 is already in use, change the port mapping in `docker-compose.yml`:
```yaml
ports:
  - "8081:8080"  # Use port 8081 on host
```

Then access at: `http://localhost:8081`

### Permission Issues (Linux/Mac)

If you encounter permission issues with volume mounts:
```bash
sudo chown -R $USER:$USER data/
```

### Container Won't Start

Check the logs:
```bash
docker logs backup-utility
```

### Rebuild After Code Changes

After modifying the Java code, rebuild the image:
```bash
docker-compose up --build
```

## Production Deployment

For production, consider:

1. **Use specific Java version** in Dockerfile
2. **Multi-stage build** to reduce image size
3. **Health checks** (already included in docker-compose.yml)
4. **Resource limits** in docker-compose.yml
5. **Use Docker secrets** for sensitive data
6. **Set up logging** to external service

Example production docker-compose.yml additions:
```yaml
services:
  backup-app:
    deploy:
      resources:
        limits:
          cpus: '1'
          memory: 512M
        reservations:
          cpus: '0.5'
          memory: 256M
```

## Development Workflow

1. Make changes to `src/SimpleServer.java`
2. Rebuild: `docker-compose up --build`
3. Test: Open `http://localhost:8080`
4. View logs: `docker-compose logs -f`

## Notes

- The application compiles on container startup for simplicity
- For production, consider compiling during image build
- Data persists in mounted volumes
- The container uses OpenJDK 17 JRE for smaller image size

