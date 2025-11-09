import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/BackupServlet")
public class BackupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public BackupServlet() {
        super();
    }

    // Handles GET requests (when user opens servlet URL directly)
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Backup Servlet is running successfully!</h2>");
        out.println("<p>Use the button below to start the backup process.</p>");
        out.println("<form action='BackupServlet' method='post'>");
        out.println("<input type='submit' value='Start Backup'>");
        out.println("</form>");
        out.println("</body></html>");
    }

    // Handles POST requests (actual backup logic)
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String sourcePath = "C:/data/source";
        String backupPath = "C:/data/backup";

        File sourceDir = new File(sourcePath);
        File backupDir = new File(backupPath);

        out.println("<html><body>");
        out.println("<h2>Backup Process Started...</h2>");

        try {
            if (!sourceDir.exists()) {
                out.println("<p style='color:red;'>Source folder not found: " + sourcePath + "</p>");
                return;
            }

            if (!backupDir.exists()) {
                backupDir.mkdirs();
            }

            // Simple file copy (you can later enhance this with multi-threading)
            for (File file : sourceDir.listFiles()) {
                if (file.isFile()) {
                    FileInputStream in = new FileInputStream(file);
                    FileOutputStream outFile =
                            new FileOutputStream(new File(backupDir, file.getName()));

                    byte[] buffer = new byte[1024];
                    int len;
                    while ((len = in.read(buffer)) > 0) {
                        outFile.write(buffer, 0, len);
                    }

                    in.close();
                    outFile.close();
                }
            }

            out.println("<p style='color:green;'>Backup completed successfully!</p>");
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
            e.printStackTrace(out);
        }

        out.println("<a href='index.html'>Go Back</a>");
        out.println("</body></html>");
    }
}
