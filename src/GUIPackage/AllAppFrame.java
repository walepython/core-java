package GUIPackage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class AllApp {

    public static void main(String[] args) {

        AllAppFrame af = new AllAppFrame();

    }
}




public class AllAppFrame extends JFrame{

    JButton b1,b2,b3,b4;

    public AllAppFrame(){

        b1 = new JButton("CALCULATOR");
        b2 = new JButton("BMI");
        b3 = new JButton("MORTGAGE");



        add(b1);
        add(b2);
        add(b3);


        ActionListener al = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(e.getSource()==b1){
                    new ScientificCalcFrame();
                }

                else if(e.getSource()==b2){
                    //new Bmi();

                }

                else if(e.getSource()==b3){
                    new MortgageCalc();
                }



            }
        };

        b1.addActionListener(al);
        //b1.setBackground(Color.RED);

        b2.addActionListener(al);
        //b3.setBackground(Color.RED);
        b3.addActionListener(al);


        getContentPane().setBackground(Color.BLUE);
        setBackground(Color.BLUE);
        setLayout(new FlowLayout());
        setSize(300,300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

}
