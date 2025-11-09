# Setup Instructions - Backup Servlet Application

## 🚀 Quick Start (Easiest Method - No Dependencies!)

**This method uses Java's built-in HTTP server - no Tomcat or Maven needed!**

### Step 1: Run the Application

Simply double-click **`run.bat`** or run from command prompt:

```batch
run.bat
```

This will:
- Compile the server
- Start the web server on http://localhost:8080
- Open your browser to access the application

### Step 2: Access the Application

Once the server starts, open your browser and go to:

```
http://localhost:8080
```

You'll see the Backup Utility page. Click "Start Backup" to test the backup functionality.

### Step 3: Configure Backup Paths (Optional)

If you want to change the source and backup directories, edit `src/SimpleServer.java` and modify these lines:

```java
private static final String SOURCE_PATH = "C:/data/source";  // Change this
private static final String BACKUP_PATH = "C:/data/backup";  // Change this
```

Then recompile and run.

---

## Alternative Methods

### Method 2: Using Apache Tomcat (Traditional Servlet Approach)

If you want to use the original servlet-based approach:

1. **Download Apache Tomcat**: https://tomcat.apache.org/download-90.cgi
2. **Compile the servlet**:
   ```batch
   compile.bat
   ```
   (You'll need servlet-api.jar - download using `download-dependencies.ps1`)
3. **Deploy to Tomcat**: Copy your project folder to `[Tomcat]\webapps\backup-app`
4. **Start Tomcat** and access: `http://localhost:8080/backup-app/index.html`

### Method 3: Using Maven

If you have Maven installed:

```batch
mvn clean compile
mvn exec:java -Dexec.mainClass="SimpleServer" -Dexec.classpathScope=compile
```

---

## Troubleshooting

### Port 8080 Already in Use

If you get an error about port 8080 being in use:

1. Edit `src/SimpleServer.java`
2. Change `PORT = 8080` to another port (e.g., `8081`)
3. Recompile and run

### "Source folder not found" Error

The default source path is `C:/data/source`. You can:

1. Create this directory and add some test files, OR
2. Edit `src/SimpleServer.java` to change `SOURCE_PATH` to an existing directory

### Compilation Errors

Make sure you have Java JDK installed (not just JRE):
```batch
java -version
```

You should see something like: `openjdk version "17"` or similar.

---

## Files Overview

- **`run.bat`** - Quick start script (recommended!)
- **`SimpleServer.java`** - Standalone server (no dependencies needed)
- **`BackupServlet.java`** - Original servlet (requires Tomcat)
- **`compile.bat`** - Compiles the servlet version
- **`download-dependencies.ps1`** - Downloads required JAR files

---

## Success Indicators

✅ Server starts and shows "Backup Servlet Server Started!"
✅ Browser can access http://localhost:8080
✅ No compilation errors
✅ Backup button works (creates backup directory if source exists)

