import java.sql.*;

public class Main {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password
    static final int CHUNK = 50;

     static void importStudents(Connection con, int n, int badRoll) throws SQLException {
         con.setAutoCommit(false);
         int chunk = 0;
         try (PreparedStatement ps = con.prepareStatement("INSERT INTO student_import "
                 + "VALUES (?, ?, ?)")) {
             for (int roll = 1; roll <= n; roll++) {
                 ps.setInt(1, roll);
                 ps.setString(2, "Student" + roll);
                 ps.setInt(3, roll == badRoll ? 105 : 40 + roll % 60);
                 ps.addBatch();
                 if (roll % CHUNK == 0 || roll == n) {
                     chunk++;
                     ps.executeBatch(); // one round trip for up to 50 rows
                 }
             }
             con.commit();
             System.out.println("Import of " + n + " records committed in " + chunk
                     + " batches");
         } catch (BatchUpdateException e) {
             con.rollback();
             System.out.println("Batch " + chunk + " failed: "
                     + e.getNextException().getMessage().split("\n")[0]);
             System.out.println("Whole import rolled back");
         } finally {
             con.setAutoCommit(true);
         }
     }

     static int count(Connection con) throws SQLException {
         try (Statement st = con.createStatement();
              ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM student_import")) {
             rs.next();
             return rs.getInt(1);
         }
     }

     public static void main(String[] args) {
         try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
             try (Statement st = con.createStatement()) {
                 st.execute("DROP TABLE IF EXISTS student_import");
                 st.execute("CREATE TABLE student_import (roll INT PRIMARY KEY, name "
                         + "VARCHAR(40), marks INT CHECK (marks BETWEEN 0 AND 100))");
             }
             importStudents(con, 200, -1); // all valid
             System.out.println("Rows: " + count(con));
             try (Statement st = con.createStatement()) {








                  st.execute("DELETE FROM student_import");
              }
              importStudents(con, 200, 130); // record 130 is invalid
              System.out.println("Rows: " + count(con));
          } catch (SQLException e) {
              System.out.println("Database error: " + e.getMessage());
          }
    }
} // END OF PROGRAM