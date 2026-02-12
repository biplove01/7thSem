package org.example.Part2.Q18;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class CalculatorGUI extends JFrame implements ActionListener {
    JTextField num1, num2;
    JButton btnAdd, btnSub, btnMul;
    JLabel lblResult;

    public CalculatorGUI() {
        setTitle("Simple Calculator");
        setSize(350, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        num1 = new JTextField(10);
        num2 = new JTextField(10);

        // Load icons from the package/classpath
        btnAdd = new JButton(createIcon("/add.png"));
        btnSub = new JButton(createIcon("/sub.png"));
        btnMul = new JButton(createIcon("/mul.png"));

        lblResult = new JLabel("Result: ");

        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);

        add(new JLabel("N1:")); add(num1);
        add(new JLabel("N2:")); add(num2);
        add(btnAdd); add(btnSub); add(btnMul);
        add(lblResult);

        setVisible(true);
    }

    // Helper method to find image in the package
    private ImageIcon createIcon(String path) {
        URL imgURL = getClass().getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double n1 = Double.parseDouble(num1.getText());
            double n2 = Double.parseDouble(num2.getText());
            if (e.getSource() == btnAdd) lblResult.setText("Result: " + (n1 + n2));
            if (e.getSource() == btnSub) lblResult.setText("Result: " + (n1 - n2));
            if (e.getSource() == btnMul) lblResult.setText("Result: " + (n1 * n2));
        } catch (Exception ex) {
            lblResult.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}