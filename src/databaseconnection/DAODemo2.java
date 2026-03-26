package databaseconnection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

class StudentDemo{

    String url = "jdbc:mysql://localhost:3306/studentdetails";
    String uname = "root";
    String pass = "waminisce";

    // Add student object
    public void addStudent(Student s1) throws Exception {

        //Student s = new Student();

        String query1 = "insert into students values(?,?,?,?,?)";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        PreparedStatement st = con.prepareStatement(query1);

        st.setInt(1,s1.id);
        st.setString(2,s1.name);
        st.setInt(3,s1.age);
        st.setString(4,s1.gender);
        st.setString(5,s1.city);

        st.executeUpdate();

        System.out.println("object was add successfully");
    }
}
public class DAODemo2 {

    public static void main(String[] args) throws Exception {

        Student s = new Student();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student id: ");
        int id = sc.nextInt();
        System.out.print("Enter student name: ");
        String name = sc.next();
        System.out.print("Enter student age: ");
        int age = sc.nextInt();
        System.out.print("Enter student gender: ");
        String gender = sc.next();
        System.out.print("Enter student city: ");
        String city = sc.next();

        s.id = id;
        s.name = name;
        s.age = age;
        s.gender = gender;
        s.city = city;

        /*s.id = 130;
        s.name ="jakob";
        s.age = 200;
        s.gender = "F";
        s.city = "London";*/

        StudentDemo sd = new StudentDemo();
        sd.addStudent(s);
    }
}
