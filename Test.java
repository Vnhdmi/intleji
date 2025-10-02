import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

class Test  {
    JFrame w = new JFrame("1");
    JButton btn1 = new JButton("Button 1") ;
    JButton btn2 = new JButton("Button 2") ;
    JButton btn3 = new JButton("Button 3") ;
    JButton btn4 = new JButton("Button 4");
    JButton btn5 = new JButton("Button 5");
 Test() {
    w.setBounds(500,500,500,500);

    w.add(BorderLayout.EAST,btn1) ;
    w.add(BorderLayout.WEST,btn2) ;
     btn1.addActionListener(e -> {
         w.add(BorderLayout.NORTH, btn3);
         w.validate();
     });
     btn2.addActionListener(e -> {
         w.add(BorderLayout.SOUTH, btn4);
         w.validate();
     });
     btn4.addActionListener(e -> {
         w.add(BorderLayout.CENTER, btn5);
         w.validate();
     });

    w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    w.setVisible(true);
 }

    public static void main(String[] args) {
        new Test() ;
    }

}