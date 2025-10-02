import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class swtest implements ActionListener {
    public static void main(String[] args) {
        new swtest();
    }

    JRadioButton rb1 = new JRadioButton("1 ", true); // 204 . 205
    JRadioButton rb2 = new JRadioButton("2 ");
    JRadioButton rb3 = new JRadioButton("3 ");
    JButton dlBtn = new JButton("Delete");
    JFrame w = new JFrame();
    JCheckBox checkBox = new JCheckBox("CheckBox"); //203
    JTextField textField = new JTextField(1);
    JButton button = new JButton("OK");

    swtest() {
        w.getContentPane().setLayout(new BoxLayout(w.getContentPane(), BoxLayout.Y_AXIS));
        button.addActionListener(this);
        ButtonGroup bg = new ButtonGroup();

        bg.add(rb1);
        bg.add(rb2);
        bg.add(rb3);

        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));

        w.getContentPane().add(textField);
        w.getContentPane().add(dlBtn);
        dlBtn.addActionListener(this);

        w.getContentPane().add(checkBox);
        w.getContentPane().add(rb1);
        w.getContentPane().add(rb2);
        w.getContentPane().add(rb3);
        w.getContentPane().add(button);
        w.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        w.setBounds(500, 500, 500, 300);
        w.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        //
        if (rb1.isSelected()) {
            System.out.println("Chosed 1");
        }
        if (rb2.isSelected()) {
            System.out.println("Chosed 2");
        }
        if (rb3.isSelected()) {
            System.out.println("Chosed 3");
        }

        if (checkBox.isSelected()) {
            System.out.println("CheckBox ON");
        } else System.out.println("CheckBox OFF");

        if (e.getSource() == dlBtn) {
            textField.setText("");
        } else if (e.getSource() == button) {
            System.out.println("Number is " + textField.getText().length());
        }

    }
}
