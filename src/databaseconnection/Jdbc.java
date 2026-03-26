package databaseconnection;

import java.sql.*;
public class Jdbc {

    public static void main(String[] args)throws Exception {

       // fetching from the database

        String url = "jdbc:mysql://localhost:3306/studentdetails";
        String uname = "root";
        String pass = "waminisce";

        //String query1 = "select id,student_name,city from students where id = 4";
        //String query2 = "select id,student_name from students";
        String query3 = "select * from students";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet res = st.executeQuery(query3);

        /*res.next();
        String info = res.getInt(1) + ":" + res.getString(2);
        System.out.println(info);*/

        /*res.next();
        String info1 = res.getInt(1) + ":" + res.getString(2);
        System.out.println(info1);*/


        while (res.next()){
            String info = res.getInt(1) + ":" + res.getString(2)+ "->"
                    + res.getInt(3) + ":" + res.getString(4)
                    + ":" + res.getString(5);
            System.out.println(info);
        }



    }
}
