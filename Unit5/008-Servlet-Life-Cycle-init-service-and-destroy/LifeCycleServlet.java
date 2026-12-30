import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet(urlPatterns = "/life", loadOnStartup = 1)
public class LifeCycleServlet extends HttpServlet {
    private int requests = 0;

     @Override
     public void init() throws ServletException {
         System.out.println("[log] init(): servlet object created and initialised (once)");
     }

     @Override
     protected void service(HttpServletRequest req,
             HttpServletResponse res) throws ServletException, IOException {
         requests++;
         System.out.println("[log] service(): request " + requests + " (" + req.getMethod()
                 + ")");
         super.service(req, res); // dispatches to doGet / doPost
     }

     @Override
     protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
         res.setContentType("text/html");
         res.getWriter().println("<p>Hello from doGet. This servlet has served " + requests
                 + " request(s).</p>");
     }

    @Override
    public void destroy() {
        System.out.println("[log] destroy(): servlet removed after " + requests
                + " requests (once)");
    }
} // END OF PROGRAM