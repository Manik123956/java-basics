import javax.swing.*;
import java.awt.event.*;

public class Swing {

    public static void main(String[] args) {

        JFrame jFrame = new JFrame();

        jFrame.setTitle("Normal Frame");

        JButton jButton = new JButton("Click Me");
        jButton.setBounds(180, 40, 100, 30);

        JLabel jLabel = new JLabel();
        jLabel.setBounds(180, 90, 250, 30);

        JTextField jTextField = new JTextField();
        jTextField.setBounds(180, 150, 250, 30);

        jFrame.add(jTextField);
        jFrame.add(jLabel);
        jFrame.add(jButton);

        jButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                jLabel.setText("Button Clicked");
            }
        });

        jFrame.setLayout(null);
        jFrame.setSize(400, 400);
        jFrame.setVisible(true);

        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // JPasswordField

        JPasswordField jPassword = new JPasswordField();

        jPassword.setBounds(150, 200, 150, 20);

        jFrame.add(jPassword);


        // Check Box

        JCheckBox c1, c2, c3;

        c1 = new JCheckBox("Pizza");
        c1.setBounds(100, 230, 150, 30);

        c2 = new JCheckBox("Burger");
        c2.setBounds(100, 260, 150, 30);

        c3 = new JCheckBox("Pasta");
        c3.setBounds(100, 290, 150, 30);

        jFrame.add(c1);
        jFrame.add(c2);
        jFrame.add(c3);


        // Radio Button

        JRadioButton j1, j2, j3;

        j1 = new JRadioButton("Male");
        j2 = new JRadioButton("Female");
        j3 = new JRadioButton("Other");

        j1.setBounds(100, 320, 80, 30);
        j2.setBounds(180, 320, 100, 30);
        j3.setBounds(280, 320, 80, 30);

        ButtonGroup bg = new ButtonGroup();

        bg.add(j1);
        bg.add(j2);
        bg.add(j3);

        jFrame.add(j1);
        jFrame.add(j2);
        jFrame.add(j3);
    }
}