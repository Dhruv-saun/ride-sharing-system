import java.awt.*;
import javax.swing.*;

public class front {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Ride Sharing Form");

        frame.setSize(250, 150);
        frame.setLayout(new GridLayout(4, 2));

        JTextField driver = new JTextField(5);
        JTextField student = new JTextField(5);
        JTextField college = new JTextField(5);

        JButton submit = new JButton("Submit");

        submit.setBackground(Color.WHITE);

        frame.add(new JLabel("Driver Name"));
        frame.add(driver);

        frame.add(new JLabel("Student Name"));
        frame.add(student);

        frame.add(new JLabel("College ID"));
        frame.add(college);

        frame.add(new JLabel(""));
        frame.add(submit);

        submit.addActionListener(e -> {

            String d = driver.getText();
            String s = student.getText();
            String c = college.getText();

            JOptionPane.showMessageDialog(frame,
                    "Driver: " + d +
                            "\nStudent: " + s +
                            "\nCollege ID: " + c);

        });

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}