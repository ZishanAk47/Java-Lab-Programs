import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String name = req.getParameter("name");
        if (name == null) { // first visit: send the forms
            out.println("<h3>GET form</h3><form method='get' action='register'>Name "
                    + "<input name='name'> <input type='submit'></form>");
            out.println("<h3>POST form</h3><form method='post' action='register'>Name "
                    + "<input name='name'> Course <input name='course'> <input "
                    + "type='submit'></form>");
            return;
        }
        out.println("<p>GET: hello " + name + ". The data was visible in the URL: "
                + req.getQueryString() + "</p>");
    }

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        String name = req.getParameter("name"), course = req.getParameter("course");
        PrintWriter out = res.getWriter();
        if (name == null || name.isBlank()) {
            out.println("<p>POST: name is required</p>");
            return;
        }
        out.println("<p>POST: registered " + name + " for " + course
                + ". The data was sent in the request body.</p>");
    }
} // END OF PROGRAM