import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.*;

@WebServlet(urlPatterns = "/config", initParams = {
        @WebInitParam(name = "adminEmail", value = "admin@college.example"),
        @WebInitParam(name = "pageSize", value = "20")})
public class ConfigServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        ServletConfig cfg = getServletConfig(); // this servlet only
        ServletContext ctx = getServletContext(); // whole application
        Integer visits = (Integer) ctx.getAttribute("visits");
        visits = visits == null ? 1 : visits + 1;
        ctx.setAttribute("visits", visits);
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h3>ServletConfig (servlet " + cfg.getServletName() + ")</h3>");
        out.println("<p>adminEmail = " + cfg.getInitParameter("adminEmail") + ", pageSize = "
                + cfg.getInitParameter("pageSize") + "</p>");
        out.println("<h3>ServletContext (application)</h3>");
        out.println("<p>college = " + ctx.getInitParameter("college") + ", academicYear = "
                + ctx.getInitParameter("academicYear") + "</p>");
        out.println("<p>visits stored in the context: " + visits + "</p>");
    }
} // END OF PROGRAM