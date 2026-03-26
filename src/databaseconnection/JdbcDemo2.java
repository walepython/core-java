package databaseconnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class JdbcDemo2 {

    public static void main(String[] args) throws Exception {

        // Inserting records in to the database

        String url = "jdbc:mysql://localhost:3306/studentdetails";
        String uname = "root";
        String pass = "waminisce";

        int id = 23;
        String name = "david1";
        int age = 67;
        String gender = "M";
        String city = "alabama";

        //String query1 = "insert into students values(123,'david',32,'M','chicago')";
        String query1 =  "insert into students value(?,?,?,?,?)";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        //Statement st = con.createStatement();

        PreparedStatement st = con.prepareStatement(query1);
        st.setInt(1,id);
        st.setString(2,name);
        st.setInt(3,age);
        st.setString(4,gender);
        st.setString(5,city);

        int num = st.executeUpdate();
        System.out.println("number of affected row/s: " + num);

    }
}
