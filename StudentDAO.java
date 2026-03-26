package com.cambridge.arrays;
import java.sql.*;
public class StudentDAO{
    Connection con;
    public StudentDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        con=DriverManager.getConnection("jdbc:mysql://localhost:3306/college","root","root123" );
}
    public void addStudent(int id, String name, String email) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO student VALUES (?, ?, ?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, email);
        ps.executeUpdate();
    }
    public void getStudentById(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM student WHERE id=?"
        );
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println(rs.getInt(1) + " "
                    + rs.getString(2) + " "
                    + rs.getString(3));
        }
    }
    public void getAllStudents() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM student");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " "
                    + rs.getString(2) + " "
                    + rs.getString(3));
        }
    }
    public boolean updateStudentEmail(int id, String email) throws Exception {
        PreparedStatement ps = con.prepareStatement("UPDATE student SET email=? WHERE id=?");
        ps.setString(1,email);
        ps.setInt(2,id);
        return ps.executeUpdate()>0;
    }
    public boolean deleteStudent(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement("DELETE FROM student WHERE id=?");
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    }
}
