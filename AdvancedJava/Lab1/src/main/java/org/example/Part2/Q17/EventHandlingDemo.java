package org.example.Part2.Q17;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// 4. At another class
class ExternalHandler implements ActionListener {
    public void actionPerformed(ActionEvent e) {
        System.out.println("Handled by External Class");
    }
}

public class EventHandlingDemo extends JFrame implements ActionListener {
    JButton b1, b2, b3, b4;

    public EventHandlingDemo() {
        setTitle("Event Handling Techniques");
        setLayout(new FlowLayout());
        setSize(300, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        b1 = new JButton("Same Class");
        b2 = new JButton("Inner Class");
        b3 = new JButton("Anonymous Class");
        b4 = new JButton("External Class");

        // 1. Logic within same class
        b1.addActionListener(this);

        // 2. Logic within inner class
        b2.addActionListener(new MyInnerHandler());

        // 3. Logic within anonymous inner class
        b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("Handled by Anonymous Inner Class");
            }
        });

        // 4. Logic at another class
        b4.addActionListener(new ExternalHandler());

        add(b1); add(b2); add(b3); add(b4);
        setVisible(true);
    }

    // Implementation for b1 (Same Class)
    public void actionPerformed(ActionEvent e) {
        System.out.println("Handled by Same Class");
    }

    // 2. Inner class implementation
    class MyInnerHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            System.out.println("Handled by Inner Class");
        }
    }

    public static void main(String[] args) {
        new EventHandlingDemo();
    }
}
