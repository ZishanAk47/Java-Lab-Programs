import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/theme")
public class ThemeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        String chosen = req.getParameter("theme");
        if (chosen != null) {
            Cookie c = new Cookie("theme", chosen);
            c.setMaxAge(7 * 24 * 60 * 60); // keep for 7 days
            res.addCookie(c);
            res.getWriter().println("<p>Preference saved: " + chosen + "</p>");
            return;
        }
        String theme = "light (default, no cookie yet)";
        if (req.getCookies() != null) {
            for (Cookie c : req.getCookies()) {
                if (c.getName().equals("theme")) theme = c.getValue()
                        + " (remembered from cookie)";
            }
        }
        res.getWriter().println("<p>Your theme: " + theme + "</p>");
    }
} // END OF PROGRAM