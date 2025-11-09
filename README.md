# Java Backup Utility Application

A Java web application that performs file backup operations. Works with or without a servlet container!

## 🚀 Quick Start (Easiest Method!)

**Just double-click `run.bat`** - That's it! No Tomcat, no Maven, no dependencies needed.

The application will:
- Compile automatically
- Start a web server on http://localhost:8080
- Be ready to use in your browser

### Steps:
1. Double-click **`run.bat`**
2. Wait for "Server running at: http://localhost:8080"
3. Open your browser to `http://localhost:8080`
4. Click "Start Backup" to test

---

## Project Structure
```
.
├── run.bat                    # ⭐ Quick start - just run this!
├── src/
│   ├── SimpleServer.java      # Standalone server (no dependencies)
│   └── BackupServlet.java     # Original servlet (requires Tomcat)
├── index.html                 # HTML form
├── WEB-INF/
│   └── web.xml               # Servlet configuration
└── compile.bat               # Compile servlet version
```

## Prerequisites
- **Java JDK 8 or higher** (you have Java 17 ✓)

## Methods to Run

### ⭐ Method 1: Standalone Server (Recommended)
**No dependencies needed!**

```batch
run.bat
```

This uses Java's built-in HTTP server. Works immediately!

### Method 2: Apache Tomcat (Traditional)
For the servlet-based version:

1. Download Tomcat from https://tomcat.apache.org/
2. Run `download-dependencies.ps1` to get servlet-api.jar
3. Run `compile.bat`
4. Deploy to Tomcat's `webapps` folder
5. Start Tomcat

### Method 3: Maven
If you have Maven installed:
```batch
mvn clean compile
mvn exec:java -Dexec.mainClass="SimpleServer"
```

## Configuration

Edit `src/SimpleServer.java` to change backup paths:
```java
private static final String SOURCE_PATH = "C:/data/source";
private static final String BACKUP_PATH = "C:/data/backup";
```

## Troubleshooting

- **Port 8080 in use?** Edit `SimpleServer.java` and change `PORT = 8080` to another port
- **"Source folder not found"?** Create `C:/data/source` or change the path in `SimpleServer.java`
- **Compilation errors?** Make sure you have JDK (not just JRE): `java -version`

## Important Notes

- **DO NOT** open `.java` files directly in browser using `file://` protocol
- Always use `http://localhost:8080` URLs
- The application creates backup directories automatically if they don't exist

For detailed instructions, see **SETUP_INSTRUCTIONS.md**

