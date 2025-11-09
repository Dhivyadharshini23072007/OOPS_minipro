# Commands to Run Your Application

## 🚀 Quick Commands

### In PowerShell (Current Terminal)

**Option 1: Use the PowerShell script**
```powershell
.\run.ps1
```

**Option 2: Run the batch file**
```powershell
cmd /c run.bat
```

**Option 3: Manual commands (step by step)**
```powershell
# Step 1: Compile
javac -encoding UTF-8 src\SimpleServer.java

# Step 2: Run (in one command, or run separately)
java -cp src SimpleServer
```

---

### In Command Prompt (CMD)

**Option 1: Use the batch file**
```cmd
run.bat
```

**Option 2: Manual commands**
```cmd
javac -encoding UTF-8 src\SimpleServer.java
java -cp src SimpleServer
```

---

## 📋 What Each Command Does

1. **`javac -encoding UTF-8 src\SimpleServer.java`**
   - Compiles your Java server code
   - Creates `SimpleServer.class` file

2. **`java -cp src SimpleServer`**
   - Runs the compiled server
   - Starts on port 8080
   - Access at: http://localhost:8080

---

## ✅ After Running

Once you see:
```
========================================
Backup Servlet Server Started!
========================================
Server running at: http://localhost:8080
```

1. **Open your browser**
2. **Go to:** `http://localhost:8080`
3. **Test the backup functionality**

---

## 🛑 To Stop the Server

Press **`Ctrl + C`** in the terminal where it's running

---

## 🔧 Troubleshooting

**Port 8080 already in use?**
- Kill the process using port 8080, OR
- Edit `src\SimpleServer.java` and change `PORT = 8080` to `PORT = 8081`
- Then recompile and run

**Compilation errors?**
- Make sure Java JDK is installed: `java -version`
- Make sure you're in the project directory

**Want to change backup paths?**
- Edit `src\SimpleServer.java` lines 17-18:
  ```java
  private static final String SOURCE_PATH = "C:/data/source";
  private static final String BACKUP_PATH = "C:/data/backup";
  ```

