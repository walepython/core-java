package databaseconnection;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

class Student{
    int id;
    String name;
    int age;
    String gender;
    String city;

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                '}';
    }
}

class StudentDao{

    String url = "jdbc:mysql://localhost:3306/studentdetails";
    String uname = "root";
    String pass = "waminisce";

    // to get a perticular student


    public Student getStudent(int id) throws Exception {
        Student s = new Student();
        s.id = id;

        String query1 = " select student_name from students where id =" +id;

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query1);
        rs.next();
        String name = rs.getString(1);
        s.name = name;
        return s;
    }

    // to get all the students

    public List<Student> getStudents() throws Exception {

        List<Student> students = new ArrayList<>();

        String query1 = "select id,student_name from students";

        Class.forName("java.sql.Driver");
        Connection con = DriverManager.getConnection(url,uname,pass);
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query1);

        while(rs.next()){
            // rs.next();
            Student s = new Student();
            int id = rs.getInt(1);
            String name = rs.getString(2);

            s.id = id;
            s.name = name;
            students.add(s);

        }
        return students;
    }
}



public class DataAccessObject {

    public static void main(String[] args) throws Exception {

        StudentDao sd = new StudentDao();
        Student s1 = sd.getStudent(8);

        System.out.println(s1.name);

       // List<Student> students = sd.getStudents();
        //System.out.println(students);

        //students.forEach(n-> System.out.println(n.name));

        /*for(Student s : students){
            System.out.println(s.id + ":" + s.name);
            System.out.println(s);
        }*/

    }
}


