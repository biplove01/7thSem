package org.example.Part2.Q15;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class SwingGUIDemo {
    public static void main(String[] args) {
        // Frame Window with Title
        JFrame frame = new JFrame("CSIT 7th - Swing Lab");

        // Custom Logo Icon (Replace 'logo.png' with your file)
        ImageIcon logo = new ImageIcon("logo.png");
        frame.setIconImage(logo.getImage());

        frame.setLayout(new FlowLayout());
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label with Name
        JLabel nameLabel = new JLabel("Developer: Biplove");
        frame.add(nameLabel);

        // Label with Icon
        JLabel iconLabel = new JLabel("Status:", new ImageIcon("label_icon.png"), JLabel.CENTER);
        frame.add(iconLabel);

        // Text Field with Colorful Border and Tooltip
        JTextField textField = new JTextField(20);
        textField.setBorder(new LineBorder(Color.MAGENTA, 2));
        textField.setToolTipText("Enter your username here");
        frame.add(textField);

        // Password Field
        JPasswordField passField = new JPasswordField(20);
        frame.add(new JLabel("Password:"));
        frame.add(passField);

        // Text Area with ScrollBars
        JTextArea textArea = new JTextArea(5, 20);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        frame.add(scrollPane);

        // Check box
        JCheckBox checkBox = new JCheckBox("Subscribe to Newsletter");
        frame.add(checkBox);

        // Radio Buttons (grouped)
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1); bg.add(r2);
        frame.add(r1); frame.add(r2);

        // Combo Box
        String[] cities = {"Kathmandu", "Pokhara", "Lalitpur"};
        JComboBox<String> comboBox = new JComboBox<>(cities);
        frame.add(comboBox);

        // Push Button
        JButton btn = new JButton("Submit Data");
        frame.add(btn);

        frame.setVisible(true);
    }
}