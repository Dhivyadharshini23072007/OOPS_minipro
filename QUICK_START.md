# Quick Start Guide - Get Your Application Running

## Option 1: Simple Setup with Embedded Server (Recommended for Quick Testing)

### Step 1: Download Required JAR Files

You need to download these JAR files and place them in a `lib` folder:

1. **Servlet API JAR**: Download from https://mvnrepository.com/artifact/javax.servlet/javax.servlet-api/4.0.1
   - Direct download: https://repo1.maven.org/maven2/javax/servlet/javax.servlet-api/4.0.1/javax.servlet-api-4.0.1.jar
   - Save as: `lib\servlet-api.jar`

2. **Jetty JARs** (for embedded server):
   - Download from: https://repo1.maven.org/maven2/org/eclipse/jetty/jetty-server/9.4.51.v20230217/jetty-server-9.4.51.v20230217.jar
   - Save as: `lib\jetty-server-9.4.51.v20230217.jar`
   
   - Download from: https://repo1.maven.org/maven2/org/eclipse/jetty/jetty-webapp/9.4.51.v20230217/jetty-webapp-9.4.51.v20230217.jar
   - Save as: `lib\jetty-webapp-9.4.51.v20230217.jar`

### Step 2: Compile the Application

Run:
```
compile.bat
```

Or manually:
```
mkdir WEB-INF\classes
javac -cp "lib\servlet-api.jar" -d WEB-INF\classes src\BackupServlet.java
```

### Step 3: Run the Server

Run:
```
run-server.bat
```

---

## Option 2: Using Apache Tomcat (Traditional Method)

### Step 1: Download Apache Tomcat
- Download from: https://tomcat.apache.org/download-90.cgi
- Extract to a folder (e.g., `C:\Program Files\Apache Tomcat`)

### Step 2: Compile Your Servlet

1. Create classes directory:
   ```
   mkdir WEB-INF\classes
   ```

2. Compile (adjust path to your Tomcat installation):
   ```
   javac -cp "C:\Program Files\Apache Tomcat\lib\servlet-api.jar" -d WEB-INF\classes src\BackupServlet.java
   ```

### Step 3: Deploy to Tomcat

1. Copy your entire project folder to: `[Tomcat Installation]\webapps\backup-app`
2. Start Tomcat by running: `[Tomcat Installation]\bin\startup.bat`
3. Open browser: `http://localhost:8080/backup-app/index.html`

---

## Option 3: Using Maven (If You Install Maven)

1. Install Maven from: https://maven.apache.org/download.cgi
2. Run:
   ```
   mvn clean package
   mvn tomcat7:run
   ```
3. Access: `http://localhost:8080/backup-servlet-1.0.0/index.html`

---

## Troubleshooting

- **"File not found" error**: Never open servlet files directly in browser. Always use `http://` URLs through a web server.
- **Port 8080 in use**: Change the port in the launcher or stop other services using port 8080.
- **Compilation errors**: Make sure you have the servlet-api.jar in the classpath.

