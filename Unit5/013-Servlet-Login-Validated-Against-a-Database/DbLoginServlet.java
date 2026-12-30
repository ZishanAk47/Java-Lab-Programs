import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.security.MessageDigest;
import java.sql.*;
import java.util.HexFormat;

@WebServlet("/dblogin")
public class DbLoginServlet extends HttpServlet {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password

     static String sha256(String s) {
         try {
             byte[] hash = MessageDigest.getInstance("SHA-256").digest(s.getBytes("UTF-8"));
             return HexFormat.of().formatHex(hash);
         } catch (Exception e) {
             throw new IllegalStateException(e);
         }
     }

     @Override
     public void init() throws ServletException {
         try {
             Class.forName("org.postgresql.Driver"); // needed inside a web application
             try (Connection con = DriverManager.getConnection(URL, USER,
                     PASS); Statement st = con.createStatement()) {
                 st.execute("CREATE TABLE IF NOT EXISTS app_user (username VARCHAR(30) "
                         + "PRIMARY KEY, pass_hash CHAR(64))");
                 st.execute("INSERT INTO app_user VALUES ('fathima', '" + sha256("java123")
                         + "') ON CONFLICT DO NOTHING");
             }
         } catch (Exception e) {
             throw new ServletException("Database setup failed", e);
         }
     }

     @Override
     protected void doPost(HttpServletRequest req,
             HttpServletResponse res) throws IOException {
         res.setContentType("text/html");
         String user = req.getParameter("user"), pass = req.getParameter("password");
         if (user == null || pass == null || user.isBlank() || pass.isBlank()) {
             res.getWriter().println("<p>Failure: user name and password are required</p>");
             return;
         }
         String sql = "SELECT pass_hash FROM app_user WHERE username = ?";
         try (Connection con = DriverManager.getConnection(URL, USER,
                 PASS); PreparedStatement ps = con.prepareStatement(sql)) {
             ps.setString(1, user);
             try (ResultSet rs = ps.executeQuery()) {
                 boolean ok = rs.next() && rs.getString(1).equals(sha256(pass));
                 res.getWriter().println(ok ? "<p>Success: welcome, " + user + "</p>"
                         : "<p>Failure: invalid user name or password</p>");
             }









           } catch (SQLException e) {
               res.sendError(500, "Database error");
           }
     }
 } // END OF PROGRAM