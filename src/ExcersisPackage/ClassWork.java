package ExcersisPackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClassWork {

    public static void main(String[] args) {
        new FirstCalc1();
    }

}

class FirstCalc1 extends JFrame {
    JLabel l1, l2, l3,l4,l5,l6;
    JTextField f1, f2,f3,f4,f5;
    JButton b1;

    String url = "jdbc:mysql://localhost:3306/studentdetails";
    String uname = "root";
    String pass = "waminisce";


    public FirstCalc1() {

        l1 = new JLabel("StudentID: ");
        l2 = new JLabel(" ");
        l3 = new JLabel("StudentName");
        l4 = new JLabel("StudentAge");
        l5 = new JLabel("City");
        l6 = new JLabel("Gender");
        f1 = new JTextField(20);
        f2 = new JTextField(20);
        f3 = new JTextField(20);
        f4 = new JTextField(20);
        f5 = new JTextField(20);


        b1 = new JButton("ADD");

        add(l1);
        add(f1);
        add(l3);
        add(f2);
        add(l4);
        add(f3);
        add(l5);
        add(f4);
        add(l6);
        add(f5);
        add(b1);
        add(l2);

        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int ID = Integer.parseInt(f1.getText());
                String Name = f2.getText();
                int Age = Integer.parseInt(f3.getText());
                String City = f4.getText();
                String Gender = f5.getText();

                String query1 = "insert into students values(?,?,?,?,?)";

                try {
                    Class.forName("java.sql.Driver");
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
                Connection con = null;
                try {
                    con = DriverManager.getConnection(url,uname,pass);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                try {
                    PreparedStatement st = con.prepareStatement(query1);

                    st.setInt(1,ID);
                    st.setString(2,Name);
                    st.setInt(3,Age);
                    st.setString(4,City);
                    st.setString(5,Gender);

                    st.executeUpdate();

                    l2.setText("object was add successfully");
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

            }
        };
        b1.addActionListener(al);

        setLayout(new FlowLayout());
        setSize(350,350);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
