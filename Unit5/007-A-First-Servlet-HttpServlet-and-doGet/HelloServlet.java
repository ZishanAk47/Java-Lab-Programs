import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String user = req.getParameter("user");
        out.println("<html><body>");
        out.println("<h2>Hello, " + (user == null ? "guest" : user) + "!</h2>");
        out.println("<p>Method: " + req.getMethod() + ", URI: " + req.getRequestURI()
                + "</p>");
        out.println("<p>Sent by a client with User-Agent: " + req.getHeader("User-Agent")
                + "</p>");
        out.println("</body></html>");
    }
} // END OF PROGRAM