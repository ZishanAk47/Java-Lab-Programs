import java.sql.*;

public class Main {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password

     static boolean insertBatch(Connection con, Object[][] rows) throws SQLException {
         con.setAutoCommit(false);
         try (PreparedStatement ps = con.prepareStatement("INSERT INTO student_batch "
                 + "VALUES (?, ?, ?)")) {
             for (Object[] r : rows) {
                 ps.setInt(1, (Integer) r[0]);
                 ps.setString(2, (String) r[1]);
                 ps.setInt(3, (Integer) r[2]);
                 ps.addBatch(); // queue the statement
             }
             int[] counts = ps.executeBatch(); // send all at once
             con.commit();
             System.out.println("Committed batch of " + counts.length + " records");
             return true;
         } catch (BatchUpdateException e) {
             con.rollback();
             System.out.println("Batch failed (SQLState " + e.getSQLState()
                     + "), rolled back: no record of this batch is saved");
             return false;
         } finally {
             con.setAutoCommit(true);
         }
     }

     static int count(Connection con) throws SQLException {
         try (Statement st = con.createStatement();
              ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM student_batch")) {
             rs.next();
             return rs.getInt(1);








           }
      }

     public static void main(String[] args) {
         try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
             try (Statement st = con.createStatement()) {
                 st.execute("DROP TABLE IF EXISTS student_batch");
                 st.execute("CREATE TABLE student_batch (roll INT PRIMARY KEY, name "
                         + "VARCHAR(40), marks INT)");
             }
             insertBatch(con, new Object[][] {{1, "Asha", 81}, {2, "Ravi", 74}, {3, "Meera",
                     92}});
             System.out.println("Rows in table: " + count(con));
             insertBatch(con, new Object[][] {{4, "Kiran", 66}, {5, "John", 59}, {2,
                     "Duplicate", 50}});
             System.out.println("Rows in table: " + count(con));
         } catch (SQLException e) {
             System.out.println("Database error: " + e.getMessage());
         }
     }
 } // END OF PROGRAM