import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        String user = req.getParameter("user"), pass = req.getParameter("password");
        if ("fathima".equals(user)
                 && "java123".equals(pass)) { // demo check (see the JDBC version)
            HttpSession s = req.getSession(); // creates the session
            s.setAttribute("user", user);
            s.setAttribute("role", "student");
            s.setMaxInactiveInterval(15 * 60); // 15 minutes
            res.getWriter().println("<p>Login successful. <a href='profile'>Go to "
                     + "profile</a></p>");
        } else {
            res.getWriter().println("<p>Invalid user name or password</p>");
        }
    }
} // END OF PROGRAM