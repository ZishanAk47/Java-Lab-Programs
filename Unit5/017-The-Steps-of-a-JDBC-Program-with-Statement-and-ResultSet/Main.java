import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "jdbc:postgresql://localhost:5432/college";
        Class.forName("org.postgresql.Driver"); // 1. load the driver
        try (Connection con = DriverManager.getConnection(url, "postgres",
                 "postgres"); // 2. connect
              Statement st = con.createStatement()) { // 3. statement
            st.executeUpdate("DROP TABLE IF EXISTS course"); // 4. execute SQL
            st.executeUpdate("CREATE TABLE course (code VARCHAR(10) PRIMARY KEY, title "
                     + "VARCHAR(40), credits INT)");
            int n = st.executeUpdate("INSERT INTO course VALUES ('U24IT402', 'Java "
                     + "Programming', 3), ('U24CS401', 'DBMS', 3)");
            System.out.println(n + " rows inserted");
            try (ResultSet rs = st.executeQuery("SELECT code, title, credits FROM course "
                     + "ORDER BY code")) {
                 while (rs.next()) { // 5. process the result
                     System.out.println(rs.getString("code") + " | " + rs.getString("title")
                             + " | " + rs.getInt("credits") + " credits");
                 }
            }
        } catch (SQLException e) { // 6. resources are closed automatically
            System.out.println("SQL error " + e.getSQLState() + ": " + e.getMessage());
        }
    }
} // END OF PROGRAM