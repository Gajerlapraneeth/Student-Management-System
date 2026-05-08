import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SMSGUI extends JFrame {

    JTextField nameField, rollField, courseField, marksField;

    JTable table;

    DefaultTableModel model;

    public SMSGUI() {

        setTitle("Student Management System");

        setSize(700, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        // NAME

        JLabel nameLabel = new JLabel("Name");

        nameLabel.setBounds(50, 30, 100, 30);

        add(nameLabel);

        nameField = new JTextField();

        nameField.setBounds(180, 30, 200, 30);

        add(nameField);

        // ROLL NUMBER

        JLabel rollLabel = new JLabel("Roll Number");

        rollLabel.setBounds(50, 80, 100, 30);

        add(rollLabel);

        rollField = new JTextField();

        rollField.setBounds(180, 80, 200, 30);

        add(rollField);

        // COURSE

        JLabel courseLabel = new JLabel("Course");

        courseLabel.setBounds(50, 130, 100, 30);

        add(courseLabel);

        courseField = new JTextField();

        courseField.setBounds(180, 130, 200, 30);

        add(courseField);

        // MARKS

        JLabel marksLabel = new JLabel("Marks");

        marksLabel.setBounds(50, 180, 100, 30);

        add(marksLabel);

        marksField = new JTextField();

        marksField.setBounds(180, 180, 200, 30);

        add(marksField);

        // BUTTONS

        JButton addButton = new JButton("Add Student");

        addButton.setBounds(50, 250, 150, 40);

        add(addButton);

        JButton viewButton = new JButton("View Students");

        viewButton.setBounds(220, 250, 150, 40);

        add(viewButton);

        JButton deleteButton = new JButton("Delete Student");

        deleteButton.setBounds(390, 250, 150, 40);

        add(deleteButton);

        // TABLE

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Roll No");
        model.addColumn("Course");
        model.addColumn("Marks");

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);

        pane.setBounds(50, 330, 600, 180);

        add(pane);

        // BUTTON ACTIONS

        addButton.addActionListener(e -> addStudent());

        viewButton.addActionListener(e -> viewStudents());

        deleteButton.addActionListener(e -> deleteStudent());

        setVisible(true);
    }

    // ADD STUDENT

    public void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name, rollno, course, marks) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, nameField.getText());

            ps.setString(2, rollField.getText());

            ps.setString(3, courseField.getText());

            ps.setInt(4, Integer.parseInt(marksField.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Added Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    // VIEW STUDENTS

    public void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            model.setRowCount(0);

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("rollno"),
                        rs.getString("course"),
                        rs.getInt("marks")

                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    // DELETE STUDENT

    public void deleteStudent() {

        try {

            String id = JOptionPane.showInputDialog("Enter Student ID");

            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, Integer.parseInt(id));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Deleted Successfully");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e);

        }
    }

    public static void main(String[] args) {

        new SMSGUI();
    }
}