import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;
import java.io.File;

public class ServerLauncher {
    public static void main(String[] args) throws Exception {
        int port = 8080;
        
        // Get the project root directory
        String projectRoot = new File(".").getCanonicalPath();
        
        Server server = new Server(port);
        
        WebAppContext webapp = new WebAppContext();
        webapp.setContextPath("/");
        webapp.setResourceBase(projectRoot);
        webapp.setDescriptor(projectRoot + File.separator + "WEB-INF" + File.separator + "web.xml");
        webapp.setParentLoaderPriority(true);
        
        server.setHandler(webapp);
        
        System.out.println("=========================================");
        System.out.println("Starting Backup Servlet Application...");
        System.out.println("Server running at: http://localhost:" + port);
        System.out.println("Press Ctrl+C to stop the server");
        System.out.println("=========================================");
        
        server.start();
        server.join();
    }
}

