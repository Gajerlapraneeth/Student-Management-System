// ViewStudents.java

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudents {

    public static void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== STUDENT RECORDS =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("rollno") + " | " +
                        rs.getString("course") + " | " +
                        rs.getInt("marks")
                );
            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}