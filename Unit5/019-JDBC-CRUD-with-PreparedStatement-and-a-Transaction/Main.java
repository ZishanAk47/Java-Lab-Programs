import java.sql.*;

public class Main {
    static final String URL = "jdbc:postgresql://localhost:5432/college";
    static final String USER = "postgres"; // change to your user name
    static final String PASS = "postgres"; // change to your password

     static void show(Connection con, String title) throws SQLException {
         System.out.println(title);
         try (PreparedStatement ps = con.prepareStatement("SELECT roll, name, marks FROM "
                 + "student ORDER BY roll");
              ResultSet rs = ps.executeQuery()) {
             while (rs.next()) System.out.println(" " + rs.getInt("roll") + " "
                     + rs.getString("name") + " " + rs.getInt("marks"));
         }
     }

     static void transfer(Connection con, int from, int to, int marks) throws SQLException {
         con.setAutoCommit(false); // start a transaction
         try (PreparedStatement ps = con.prepareStatement("UPDATE student SET marks = "
                 + "marks + ? WHERE roll = ?")) {
             ps.setInt(1, -marks);
             ps.setInt(2, from);
             ps.executeUpdate();
             ps.setInt(1, marks);
             ps.setInt(2, to);
             if (ps.executeUpdate() == 0) throw new SQLException("roll " + to + " not found");
             con.commit();
             System.out.println("Transaction committed: " + marks + " marks moved from "
                     + from + " to " + to);
         } catch (SQLException e) {
             con.rollback(); // undo every change of this transaction
             System.out.println("Transaction rolled back: " + e.getMessage());
         } finally {
             con.setAutoCommit(true);
         }
     }

     public static void main(String[] args) {
         try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
             try (Statement st = con.createStatement()) {
                 st.execute("DROP TABLE IF EXISTS student");
                 st.execute("CREATE TABLE student (roll INT PRIMARY KEY, name VARCHAR(40) "
                         + "NOT NULL, marks INT)");
             }
             try (PreparedStatement ins = con.prepareStatement("INSERT INTO student VALUES "
                     + "(?, ?, ?)")) { // CREATE
                 Object[][] data = {{1, "Asha", 78}, {2, "Ravi", 65}, {3, "Meera", 90}};
                 for (Object[] d : data) {
                     ins.setInt(1, (Integer) d[0]);
                     ins.setString(2, (String) d[1]);
                     ins.setInt(3, (Integer) d[2]);
                     ins.executeUpdate();
                 }
             }
             show(con, "After INSERT:"); // READ
             try (PreparedStatement up = con.prepareStatement("UPDATE student SET marks = "









                        + "? WHERE roll = ?")) {
                    up.setInt(1, 70);
                    up.setInt(2, 2);
                    System.out.println("UPDATE changed " + up.executeUpdate() + " row");
              }
              try (PreparedStatement del = con.prepareStatement("DELETE FROM student WHERE "
                      + "roll = ?")) {
                  del.setInt(1, 3);
                  System.out.println("DELETE removed " + del.executeUpdate() + " row");
              }
              show(con, "After UPDATE and DELETE:");
              transfer(con, 1, 2, 5);
              transfer(con, 1, 99, 5);
              show(con, "Final table:");
          } catch (SQLException e) {
              System.out.println("Database error: " + e.getMessage());
          }
     }
 } // END OF PROGRAM