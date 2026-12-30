import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password

     @Override
     public void init() throws ServletException {
         try {
             Class.forName("org.postgresql.Driver");
             try (Connection con = DriverManager.getConnection(URL, USER,
                     PASS); Statement st = con.createStatement()) {
                 st.execute("DROP TABLE IF EXISTS web_student"); // demo only: start empty
                 st.execute("CREATE TABLE web_student (roll INT PRIMARY KEY, name "
                         + "VARCHAR(40) NOT NULL, branch VARCHAR(10))");
             }
         } catch (Exception e) {
             throw new ServletException(e);
         }
     }

     @Override
     protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
         res.setContentType("text/html");
         PrintWriter out = res.getWriter();
         String msg = req.getParameter("msg");
         if (msg != null) out.println("<p><b>" + msg + "</b></p>");
         out.println("<form method='post'>Roll <input name='roll'> Name <input "
                  + "name='name'> Branch <input name='branch'> <input type='submit' "
                  + "value='Save'></form>");
         out.println("<table border='1'><tr><th>Roll</th><th>Name</th><th>Branch</th></tr>");
         try (Connection con = DriverManager.getConnection(URL, USER, PASS);
               PreparedStatement ps = con.prepareStatement("SELECT roll, name, branch FROM "
                       + "web_student ORDER BY roll");
               ResultSet rs = ps.executeQuery()) {
             while (rs.next()) {
                  out.println("<tr><td>" + rs.getInt(1) + "</td><td>" + rs.getString(2)
                          + "</td><td>" + rs.getString(3) + "</td></tr>");
             }
         } catch (SQLException e) {
             out.println("<tr><td colspan='3'>Database error</td></tr>");








          }
          out.println("</table>");
     }

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        String msg;
        try {
            int roll = Integer.parseInt(req.getParameter("roll").trim());
            String name = req.getParameter("name").trim();
            if (name.isEmpty()) throw new IllegalArgumentException("name is required");
            try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = con.prepareStatement("INSERT INTO web_student "
                         + "VALUES (?, ?, ?)")) {
                ps.setInt(1, roll);
                ps.setString(2, name);
                ps.setString(3, req.getParameter("branch"));
                ps.executeUpdate();
                msg = "Saved " + name;
            }
        } catch (NumberFormatException e) {
            msg = "Roll must be a number";
        } catch (IllegalArgumentException e) {
            msg = "Error: " + e.getMessage();
        } catch (SQLException e) {
            msg = "Error: roll number already exists or invalid data";
        }
        res.sendRedirect("students?msg=" + java.net.URLEncoder.encode(msg,
                "UTF-8")); // Post/Redirect/Get
    }
} // END OF PROGRAM