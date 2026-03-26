package ExcersisPackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClassTest3 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/DataGUI";
        String uname = "root";
        String pass = "waminisce";
        int id = 0;
        JFrame jf = new JFrame();

        JLabel l1 = new JLabel("First Name");
        JLabel l2 = new JLabel("Last Name");
        JLabel l3 = new JLabel("Matric No.");
        JLabel l4 = new JLabel("Test1");
        JLabel l5 = new JLabel("Test2");
        JLabel l6 = new JLabel(" ");
        JTextField f1 = new JTextField(20);
        JTextField f2 = new JTextField(20);
        JTextField f3 = new JTextField(20);
        JTextField f4 = new JTextField(20);
        JTextField f5 = new JTextField(20);

        JButton b1 = new JButton("Add to DataBase");

        jf.add(l1);
        jf.add(f1);
        jf.add(l2);
        jf.add(f2);
        jf.add(l3);
        jf.add(f3);
        jf.add(l4);
        jf.add(f4);
        jf.add(l5);
        jf.add(f5);
        jf.add(l6);
        jf.add(b1);

        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {


                String fName = f1.getText();
                String lName = f2.getText();
                String matric = f3.getText();
                double test1  = Double.parseDouble(f4.getText());
                double test2  = Double.parseDouble(f5.getText());
                double average = (test1 + test2) / 2;

                String comment;

                if (average >= 0 && average <= 11) {
                    comment = "Work Hard";
                }
                else if (average >= 12 && average <= 15) {
                    comment = "Need to Improve";
                }
                else if (average >= 16 && average <= 19) {
                    comment = "Not Bad";
                }
                else {
                    comment = "On a good course";
                }

                String query1 = "insert into Demo values(?,?,?,?,?,?,?,?)";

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
                    st.setInt(1,id);
                    st.setString(2,fName);
                    st.setString(3,lName);
                    st.setString(4,matric);
                    st.setDouble(5,test1);
                    st.setDouble(6,test2);
                    st.setDouble(7,average);
                    st.setString(8, comment);

                    st.executeUpdate();

                    l6.setText("object was add successfully");
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }

            }
        };
        b1.addActionListener(al);

        jf.setLayout(new FlowLayout());
        jf.setSize(350,350);
        jf.setVisible(true);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }
}
