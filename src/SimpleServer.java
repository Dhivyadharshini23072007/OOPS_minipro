import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple HTTP Server that serves the HTML page and handles backup requests
 * This works without requiring servlet containers like Tomcat
 */
public class SimpleServer {
    private static final int PORT = 8080;
    
    // Backup paths - can be overridden by environment variables for Docker
    private static final String SOURCE_PATH = getEnvOrDefault("SOURCE_PATH", "C:/data/source");
    private static final String BACKUP_PATH = getEnvOrDefault("BACKUP_PATH", "C:/data/backup");
    
    // Helper method to get environment variable or default value
    private static String getEnvOrDefault(String envVar, String defaultValue) {
        String value = System.getenv(envVar);
        return (value != null && !value.isEmpty()) ? value : defaultValue;
    }
    
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Serve index.html
        server.createContext("/", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                String method = exchange.getRequestMethod();
                String path = exchange.getRequestURI().getPath();
                
                if ("POST".equals(method) && path.equals("/BackupServlet")) {
                    handleBackup(exchange);
                } else if ("GET".equals(method) && path.equals("/BackupServlet")) {
                    handleBackupGet(exchange);
                } else if ("GET".equals(method) && path.equals("/preview")) {
                    handlePreview(exchange);
                } else {
                    serveIndex(exchange);
                }
            }
        });
        
        server.setExecutor(null);
        server.start();
        
        System.out.println("=========================================");
        System.out.println("Backup Servlet Server Started!");
        System.out.println("=========================================");
        System.out.println("Server running at: http://localhost:" + PORT);
        System.out.println("Open in browser: http://localhost:" + PORT);
        System.out.println("Press Ctrl+C to stop the server");
        System.out.println("=========================================");
    }
    
    private static void serveIndex(HttpExchange exchange) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>🚀 Enhanced Backup Utility</title>\n");
        html.append("    <style>\n");
        html.append(getEnhancedCSS());
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h1>🚀 Enhanced Multi-Threaded Backup Utility</h1>\n");
        html.append("        <div class=\"info-box\">\n");
        html.append("            <div class=\"info-item\">\n");
        html.append("                <strong>📂 Source:</strong> ").append(escapeHtml(SOURCE_PATH)).append("\n");
        html.append("            </div>\n");
        html.append("            <div class=\"info-item\">\n");
        html.append("                <strong>💾 Backup:</strong> ").append(escapeHtml(BACKUP_PATH)).append("\n");
        html.append("            </div>\n");
        html.append("        </div>\n");
        
        // Show file preview if source exists
        File sourceDir = new File(SOURCE_PATH);
        if (sourceDir.exists()) {
            List<FileInfo> files = new ArrayList<>();
            collectFilesRecursively(sourceDir, sourceDir, files);
            
            if (!files.isEmpty()) {
                long totalSize = files.stream().mapToLong(f -> f.size).sum();
                html.append("        <div class=\"stats-box\">\n");
                html.append("            <h3>📊 Ready to Backup</h3>\n");
                html.append("            <p><strong>Files found:</strong> ").append(files.size()).append("</p>\n");
                html.append("            <p><strong>Total size:</strong> ").append(formatFileSize(totalSize)).append("</p>\n");
                html.append("            <a href=\"/preview\" class=\"btn btn-secondary\">👁️ Preview Files</a>\n");
                html.append("        </div>\n");
            } else {
                html.append("        <div class=\"alert warning\">Source directory is empty. No files to backup.</div>\n");
            }
        } else {
            html.append("        <div class=\"alert error\">Source directory not found: ").append(escapeHtml(SOURCE_PATH)).append("</div>\n");
        }
        
        html.append("        <div class=\"actions\">\n");
        html.append("            <form action=\"BackupServlet\" method=\"post\" style=\"display: inline;\">\n");
        html.append("                <button type=\"submit\" class=\"btn btn-primary\">▶️ Start Backup</button>\n");
        html.append("            </form>\n");
        html.append("        </div>\n");
        html.append("        <div class=\"features\">\n");
        html.append("            <h3>✨ Features</h3>\n");
        html.append("            <ul>\n");
        html.append("                <li>⚡ <strong>Multi-threaded</strong> - Fast parallel file copying (8 threads)</li>\n");
        html.append("                <li>📁 <strong>Recursive backup</strong> - Includes all subdirectories</li>\n");
        html.append("                <li>📊 <strong>Detailed statistics</strong> - File count, size, and time</li>\n");
        html.append("                <li>🎨 <strong>Modern UI</strong> - Beautiful, responsive design</li>\n");
        html.append("                <li>✅ <strong>Error handling</strong> - Detailed error reporting</li>\n");
        html.append("            </ul>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        String htmlContent = html.toString();
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, htmlContent.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(htmlContent.getBytes("UTF-8"));
        os.close();
    }
    
    private static void handlePreview(HttpExchange exchange) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <title>File Preview</title>\n");
        html.append("    <style>\n");
        html.append(getEnhancedCSS());
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h2>📋 File Preview</h2>\n");
        
        File sourceDir = new File(SOURCE_PATH);
        if (!sourceDir.exists()) {
            html.append("        <div class=\"alert error\">Source directory not found!</div>\n");
        } else {
            List<FileInfo> files = new ArrayList<>();
            collectFilesRecursively(sourceDir, sourceDir, files);
            
            if (files.isEmpty()) {
                html.append("        <div class=\"alert warning\">No files found in source directory.</div>\n");
            } else {
                long totalSize = files.stream().mapToLong(f -> f.size).sum();
                html.append("        <div class=\"stats-box\">\n");
                html.append("            <p><strong>Total files:</strong> ").append(files.size()).append("</p>\n");
                html.append("            <p><strong>Total size:</strong> ").append(formatFileSize(totalSize)).append("</p>\n");
                html.append("        </div>\n");
                
                html.append("        <div class=\"file-list\">\n");
                for (FileInfo fileInfo : files) {
                    Path relativePath = sourceDir.toPath().relativize(fileInfo.file.toPath());
                    html.append("            <div class=\"file-item\">\n");
                    html.append("                📄 ").append(escapeHtml(relativePath.toString())).append(" <span class=\"file-size\">(").append(formatFileSize(fileInfo.size)).append(")</span>\n");
                    html.append("            </div>\n");
                }
                html.append("        </div>\n");
            }
        }
        
        html.append("        <div class=\"actions\">\n");
        html.append("            <a href=\"/\" class=\"btn btn-primary\">← Back to Home</a>\n");
        html.append("            <form action=\"BackupServlet\" method=\"post\" style=\"display: inline;\">\n");
        html.append("                <button type=\"submit\" class=\"btn btn-secondary\">▶️ Start Backup</button>\n");
        html.append("            </form>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        String htmlContent = html.toString();
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, htmlContent.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(htmlContent.getBytes("UTF-8"));
        os.close();
    }
    
    private static void handleBackupGet(HttpExchange exchange) throws IOException {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html>\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <title>Backup Status</title>\n");
        html.append("    <style>\n");
        html.append(getEnhancedCSS());
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h2>✅ Backup Servlet is Running</h2>\n");
        html.append("        <div class=\"alert success\">The backup service is ready to use!</div>\n");
        html.append("        <div class=\"actions\">\n");
        html.append("            <form action=\"BackupServlet\" method=\"post\" style=\"display: inline;\">\n");
        html.append("                <button type=\"submit\" class=\"btn btn-primary\">▶️ Start Backup</button>\n");
        html.append("            </form>\n");
        html.append("            <a href=\"/\" class=\"btn btn-secondary\">← Go Back</a>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");
        
        String htmlContent = html.toString();
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, htmlContent.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(htmlContent.getBytes("UTF-8"));
        os.close();
    }
    
    private static void handleBackup(HttpExchange exchange) throws IOException {
        long startTime = System.currentTimeMillis();
        StringBuilder response = new StringBuilder();
        response.append("<!DOCTYPE html>\n");
        response.append("<html><head><meta charset='UTF-8'><style>");
        response.append(getEnhancedCSS());
        response.append("</style></head><body>");
        response.append("<div class='container'>");
        response.append("<h2>🔄 Backup Process Started...</h2>");
        
        try {
            File sourceDir = new File(SOURCE_PATH);
            File backupDir = new File(BACKUP_PATH);
            
            if (!sourceDir.exists()) {
                response.append("<div class='alert error'>");
                response.append("<strong>❌ Error:</strong> Source folder not found: ").append(SOURCE_PATH);
                response.append("<br>Please create the source directory or update SOURCE_PATH in SimpleServer.java");
                response.append("</div>");
            } else {
                if (!backupDir.exists()) {
                    backupDir.mkdirs();
                    response.append("<div class='alert info'>Created backup directory: ").append(BACKUP_PATH).append("</div>");
                }
                
                // Collect all files recursively
                List<FileInfo> allFiles = new ArrayList<>();
                collectFilesRecursively(sourceDir, sourceDir, allFiles);
                
                if (allFiles.isEmpty()) {
                    response.append("<div class='alert warning'>Source directory is empty. No files to backup.</div>");
                } else {
                    response.append("<div class='stats-box'>");
                    response.append("<h3>📊 Backup Statistics</h3>");
                    response.append("<p><strong>Total files found:</strong> ").append(allFiles.size()).append("</p>");
                    long totalSize = allFiles.stream().mapToLong(f -> f.size).sum();
                    response.append("<p><strong>Total size:</strong> ").append(formatFileSize(totalSize)).append("</p>");
                    response.append("</div>");
                    
                    response.append("<div class='progress-section'>");
                    response.append("<h3>📁 Files Being Backed Up:</h3>");
                    response.append("<div class='file-list'>");
                    
                    // Multi-threaded backup
                    AtomicInteger successCount = new AtomicInteger(0);
                    AtomicInteger errorCount = new AtomicInteger(0);
                    AtomicLong totalBytesCopied = new AtomicLong(0);
                    List<String> copiedFiles = Collections.synchronizedList(new ArrayList<>());
                    List<String> errorFiles = Collections.synchronizedList(new ArrayList<>());
                    
                    ExecutorService executor = Executors.newFixedThreadPool(8); // 8 threads
                    List<Future<?>> futures = new ArrayList<>();
                    
                    for (FileInfo fileInfo : allFiles) {
                        futures.add(executor.submit(() -> {
                            try {
                                Path sourcePath = fileInfo.file.toPath();
                                Path relativePath = sourceDir.toPath().relativize(sourcePath);
                                Path destPath = backupDir.toPath().resolve(relativePath);
                                
                                // Create parent directories if needed
                                destPath.getParent().toFile().mkdirs();
                                
                                // Copy file
                                Files.copy(sourcePath, destPath, StandardCopyOption.REPLACE_EXISTING);
                                
                                long size = fileInfo.size;
                                totalBytesCopied.addAndGet(size);
                                successCount.incrementAndGet();
                                copiedFiles.add(relativePath.toString());
                            } catch (Exception e) {
                                errorCount.incrementAndGet();
                                errorFiles.add(fileInfo.file.getName() + " - " + e.getMessage());
                            }
                        }));
                    }
                    
                    // Wait for all tasks to complete
                    for (Future<?> future : futures) {
                        try {
                            future.get();
                        } catch (Exception e) {
                            errorCount.incrementAndGet();
                        }
                    }
                    
                    executor.shutdown();
                    
                    // Display results
                    for (String file : copiedFiles) {
                        response.append("<div class='file-item success'>✓ ").append(escapeHtml(file)).append("</div>");
                    }
                    
                    if (!errorFiles.isEmpty()) {
                        response.append("<div class='alert error'>");
                        response.append("<strong>Errors:</strong><br>");
                        for (String error : errorFiles) {
                            response.append("• ").append(escapeHtml(error)).append("<br>");
                        }
                        response.append("</div>");
                    }
                    
                    response.append("</div>");
                    response.append("</div>");
                    
                    long endTime = System.currentTimeMillis();
                    long duration = endTime - startTime;
                    
                    response.append("<div class='stats-box success'>");
                    response.append("<h3>✅ Backup Completed!</h3>");
                    response.append("<p><strong>Files copied:</strong> ").append(successCount.get()).append(" / ").append(allFiles.size()).append("</p>");
                    response.append("<p><strong>Total size backed up:</strong> ").append(formatFileSize(totalBytesCopied.get())).append("</p>");
                    response.append("<p><strong>Time taken:</strong> ").append(String.format("%.2f", duration / 1000.0)).append(" seconds</p>");
                    if (errorCount.get() > 0) {
                        response.append("<p><strong>Errors:</strong> <span class='error-count'>").append(errorCount.get()).append("</span></p>");
                    }
                    response.append("</div>");
                }
            }
        } catch (Exception e) {
            response.append("<div class='alert error'>");
            response.append("<strong>❌ Fatal Error:</strong> ").append(escapeHtml(e.getMessage()));
            response.append("</div>");
            e.printStackTrace();
        }
        
        response.append("<div class='actions'>");
        response.append("<a href='/' class='btn btn-primary'>← Go Back</a>");
        response.append("<a href='/BackupServlet' class='btn btn-secondary'>Refresh Status</a>");
        response.append("</div>");
        response.append("</div></body></html>");
        
        String responseStr = response.toString();
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, responseStr.getBytes("UTF-8").length);
        OutputStream os = exchange.getResponseBody();
        os.write(responseStr.getBytes("UTF-8"));
        os.close();
    }
    
    private static class FileInfo {
        File file;
        long size;
        
        FileInfo(File file, long size) {
            this.file = file;
            this.size = size;
        }
    }
    
    private static void collectFilesRecursively(File sourceDir, File currentDir, List<FileInfo> files) {
        File[] items = currentDir.listFiles();
        if (items != null) {
            for (File item : items) {
                if (item.isFile()) {
                    files.add(new FileInfo(item, item.length()));
                } else if (item.isDirectory()) {
                    collectFilesRecursively(sourceDir, item, files);
                }
            }
        }
    }
    
    private static String formatFileSize(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.2f KB", bytes / 1024.0);
        if (bytes < 1024 * 1024 * 1024) return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        return String.format("%.2f GB", bytes / (1024.0 * 1024.0 * 1024.0));
    }
    
    private static String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
    
    private static String getEnhancedCSS() {
        return "body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; " +
               "max-width: 900px; margin: 20px auto; padding: 20px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }" +
               ".container { background: white; border-radius: 10px; padding: 30px; box-shadow: 0 10px 30px rgba(0,0,0,0.3); }" +
               "h1 { color: #333; margin-top: 0; border-bottom: 3px solid #667eea; padding-bottom: 10px; }" +
               "h2 { color: #333; margin-top: 0; border-bottom: 3px solid #667eea; padding-bottom: 10px; }" +
               "h3 { color: #555; margin-top: 20px; }" +
               ".info-box { background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%); border-radius: 8px; padding: 20px; margin: 20px 0; }" +
               ".info-item { padding: 10px; margin: 5px 0; background: white; border-radius: 5px; }" +
               ".alert { padding: 15px; border-radius: 5px; margin: 15px 0; }" +
               ".alert.error { background-color: #fee; border-left: 4px solid #f00; color: #c00; }" +
               ".alert.success { background-color: #efe; border-left: 4px solid #0a0; color: #060; }" +
               ".alert.info { background-color: #e7f3ff; border-left: 4px solid #2196F3; color: #0d47a1; }" +
               ".alert.warning { background-color: #fff3cd; border-left: 4px solid #ffc107; color: #856404; }" +
               ".stats-box { background: #f8f9fa; border: 2px solid #e0e0e0; border-radius: 8px; padding: 20px; margin: 20px 0; }" +
               ".stats-box.success { background: #d4edda; border-color: #28a745; }" +
               ".stats-box h3 { margin-top: 0; }" +
               ".progress-section { margin: 20px 0; }" +
               ".file-list { max-height: 400px; overflow-y: auto; border: 1px solid #ddd; border-radius: 5px; padding: 10px; background: #fafafa; }" +
               ".file-item { padding: 8px; margin: 5px 0; border-radius: 4px; font-family: 'Courier New', monospace; font-size: 0.9em; background: #fff; }" +
               ".file-item.success { background: #e8f5e9; color: #2e7d32; }" +
               ".file-size { color: #666; font-size: 0.85em; font-weight: normal; }" +
               ".error-count { color: #d32f2f; font-weight: bold; }" +
               ".actions { margin-top: 30px; text-align: center; }" +
               ".features { margin-top: 30px; padding: 20px; background: #f8f9fa; border-radius: 8px; }" +
               ".features ul { list-style: none; padding: 0; }" +
               ".features li { padding: 10px; margin: 5px 0; background: white; border-radius: 5px; border-left: 3px solid #667eea; }" +
               ".btn { display: inline-block; padding: 12px 24px; margin: 5px; text-decoration: none; border-radius: 5px; font-weight: bold; transition: all 0.3s; border: none; cursor: pointer; font-size: 14px; }" +
               ".btn-primary { background-color: #667eea; color: white; }" +
               ".btn-primary:hover { background-color: #5568d3; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(0,0,0,0.2); }" +
               ".btn-secondary { background-color: #6c757d; color: white; }" +
               ".btn-secondary:hover { background-color: #5a6268; transform: translateY(-2px); box-shadow: 0 4px 8px rgba(0,0,0,0.2); }" +
               "button.btn { -webkit-appearance: none; -moz-appearance: none; appearance: none; }";
    }
}

