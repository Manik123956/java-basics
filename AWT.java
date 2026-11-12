import java.awt.*;
import java.awt.event.*;

public class AWT {

    Frame frame = new Frame("Hello first GUI");

    Button button = new Button("click me");

    TextField textfield = new TextField();

    Label label = new Label("Hello friends");

    AWT() {

        button.setBounds(20, 40, 80, 30);

        button.setBackground(Color.CYAN);

        button.setForeground(Color.WHITE);

        textfield.setBounds(20, 120, 150, 30);

        label.setBounds(20, 90, 150, 30);

        button.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                label.setText("Button clicked successfully");

            }
        });

        frame.add(textfield);
        frame.add(label);
        frame.add(button);

        frame.setSize(400, 300);

        frame.setLayout(null);

        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                frame.dispose();

            }
        });
    }

    public static void main(String[] args) {

        AWT d1 = new AWT();

    }
}