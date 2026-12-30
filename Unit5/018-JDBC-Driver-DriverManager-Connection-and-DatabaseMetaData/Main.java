import java.sql.*;

public class Main {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password

    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver"); // step 1: load the driver
        } catch (ClassNotFoundException e) {
            System.out.println("Driver jar not on the classpath");
            return;
        }
        try (Connection con = DriverManager.getConnection(URL, USER,
                PASS)) { // step 2: connect
            DatabaseMetaData md = con.getMetaData();
            System.out.println("Database : " + md.getDatabaseProductName() + " "
                    + md.getDatabaseMajorVersion());
            System.out.println("Driver : " + md.getDriverName() + " "
                    + md.getDriverVersion());
            System.out.println("JDBC version : " + md.getJDBCMajorVersion() + "."
                    + md.getJDBCMinorVersion());
            System.out.println("URL : " + md.getURL());
            System.out.println("User : " + md.getUserName());
            System.out.println("Transactions supported : " + md.supportsTransactions());
            System.out.println("Batch updates supported: " + md.supportsBatchUpdates());
            try (Statement st = con.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS meta_demo (id INT PRIMARY KEY)");
            }
            System.out.print("Tables in schema public containing 'meta':");
            try (ResultSet rs = md.getTables(null, "public", "%meta%",
                    new String[] {"TABLE"})) {
                while (rs.next()) System.out.print(" " + rs.getString("TABLE_NAME"));
            }
            System.out.println();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
} // END OF PROGRAM