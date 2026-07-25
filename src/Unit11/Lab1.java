package Unit11;

import javax.swing.*;

    public class Lab1 {

        public static void main(String[] args) {

            JFrame frame = new JFrame("Simple Form");
            frame.setSize(3000,2000);
            frame.setLayout(null);

            JLabel nameLabel = new JLabel("Name:");
            nameLabel.setBounds(20,20,80,25);
            frame.add(nameLabel);

            JTextField nameField = new JTextField();
            nameField.setBounds(100,20,160,25);
            frame.add(nameField);

            JLabel ageLabel = new JLabel("Age:");
            ageLabel.setBounds(20,60,80,25);
            frame.add(ageLabel);

            JTextField ageField = new JTextField();
            ageField.setBounds(100,60,160,25);
            frame.add(ageField);

            JButton submit = new JButton("Submit");
            submit.setBounds(100,100,80,25);
            frame.add(submit);

            frame.setVisible(true);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }
    }




