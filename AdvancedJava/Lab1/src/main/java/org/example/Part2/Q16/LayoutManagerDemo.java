package org.example.Part2.Q16;

import javax.swing.*;
import java.awt.*;

public class LayoutManagerDemo extends JFrame {

    public LayoutManagerDemo() {
        setTitle("Java Layout Managers");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabs = new JTabbedPane();

        // 1. Flow Layout (Default for JPanel)
        JPanel flowPanel = new JPanel(new FlowLayout());
        flowPanel.add(new JButton("Button 1"));
        flowPanel.add(new JButton("Button 2"));
        flowPanel.add(new JButton("Button 3"));
        tabs.addTab("Flow", flowPanel);

        // 2. Border Layout
        JPanel borderPanel = new JPanel(new BorderLayout());
        borderPanel.add(new JButton("North"), BorderLayout.NORTH);
        borderPanel.add(new JButton("South"), BorderLayout.SOUTH);
        borderPanel.add(new JButton("East"), BorderLayout.EAST);
        borderPanel.add(new JButton("West"), BorderLayout.WEST);
        borderPanel.add(new JButton("Center"), BorderLayout.CENTER);
        tabs.addTab("Border", borderPanel);

        // 3. Grid Layout (rows, cols)
        JPanel gridPanel = new JPanel(new GridLayout(2, 3));
        for (int i = 1; i <= 6; i++) gridPanel.add(new JButton("B" + i));
        tabs.addTab("Grid", gridPanel);

        // 4. GridBag Layout (Most flexible)
        JPanel gbcPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0; gbcPanel.add(new JButton("Pos 0,0"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbcPanel.add(new JButton("Pos 1,0"), gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2; // Span two columns
        gbcPanel.add(new JButton("Spanning 2 Columns"), gbc);
        tabs.addTab("GridBag", gbcPanel);

        // 5. Group Layout
        JPanel groupPanel = new JPanel();
        GroupLayout group = new GroupLayout(groupPanel);
        groupPanel.setLayout(group);
        group.setAutoCreateGaps(true);
        group.setAutoCreateContainerGaps(true);

        JButton b1 = new JButton("Group B1");
        JButton b2 = new JButton("Group B2");

        group.setHorizontalGroup(group.createSequentialGroup()
                .addComponent(b1).addComponent(b2));
        group.setVerticalGroup(group.createParallelGroup(GroupLayout.Alignment.BASELINE)
                .addComponent(b1).addComponent(b2));
        tabs.addTab("Group", groupPanel);

        add(tabs);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LayoutManagerDemo();
    }
}
