# 🐳 Quick Start with Docker

## Prerequisites
- Docker Desktop installed and running
- Docker Compose (included with Docker Desktop)

## 🚀 Quick Start (3 Steps)

### Step 1: Build and Run
```bash
docker-compose up --build
```

Or use the helper script:
```bash
.\docker-run.ps1
# or
.\docker-run.bat
```

### Step 2: Access Application
Open your browser: **http://localhost:8080**

### Step 3: Add Files to Backup
Place files in `data/source/` directory, then click "Start Backup" in the web interface.

## 📁 Directory Structure

```
.
├── data/
│   ├── source/    ← Put your files here to backup
│   └── backup/    ← Backed up files will be here
├── src/
│   └── SimpleServer.java
├── Dockerfile
├── docker-compose.yml
└── DOCKER.md (full documentation)
```

## 🔧 Common Commands

### Start Container
```bash
docker-compose up -d
```

### View Logs
```bash
docker-compose logs -f
```

### Stop Container
```bash
docker-compose down
```

### Restart Container
```bash
docker-compose restart
```

### Rebuild After Code Changes
```bash
docker-compose up --build
```

## 🎯 Features

- ✅ Multi-threaded backup (8 threads)
- ✅ Recursive directory backup
- ✅ Detailed statistics
- ✅ Modern web UI
- ✅ File preview
- ✅ Error handling

## 📝 Notes

- Files in `data/source/` will be backed up to `data/backup/`
- The application runs on port 8080
- Data persists in mounted volumes
- Container automatically restarts on failure

## 🆘 Troubleshooting

**Port 8080 already in use?**
- Change port in `docker-compose.yml`: `"8081:8080"`

**Docker not running?**
- Start Docker Desktop
- Wait for it to fully start

**Permission errors?**
- On Linux/Mac: `sudo chown -R $USER:$USER data/`

For more details, see **DOCKER.md**

