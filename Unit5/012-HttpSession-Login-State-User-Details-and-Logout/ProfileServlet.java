 import jakarta.servlet.annotation.WebServlet;
 import jakarta.servlet.http.*;
 import java.io.IOException;

 @WebServlet("/profile")
 public class ProfileServlet extends HttpServlet {
     @Override
     protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
         res.setContentType("text/html");
         HttpSession s = req.getSession(false); // do not create a new session
         if (s == null || s.getAttribute("user") == null) {
             res.getWriter().println("<p>Please log in first</p>");
             return;
         }
         res.getWriter().println("<p>User: " + s.getAttribute("user") + ", role: "
                  + s.getAttribute("role")
                  + ", session timeout: " + s.getMaxInactiveInterval() + " s</p>");
     }
 } // END OF FILE









