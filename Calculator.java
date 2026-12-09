/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.project1.java;

/**
 *
 * @author mohamed nour
 */
import javax.swing.*;
import java.awt.*;

public class Calculator extends JFrame {
    private final JTextField screen = new JTextField("0");
    private double first = 0;
    private String op = "";
    private boolean newNumber = true;

    public Calculator() {
        setTitle("Calculator");
        setSize(320, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        screen.setFont(new Font("Arial", Font.BOLD, 30));
        screen.setHorizontalAlignment(JTextField.RIGHT);
        screen.setEditable(false);
        add(screen, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(5, 4, 5, 5));
        String[] keys = {
            "C", "DEL", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "+/-", "="
        };
        for (String k : keys) {
            JButton b = new JButton(k);
            b.setFont(new Font("Arial", Font.BOLD, 18));
            b.addActionListener(e -> press(k));
            grid.add(b);
        }
        add(grid, BorderLayout.CENTER);
    }

    private double value() {
        return Double.parseDouble(screen.getText());
    }

    private String fmt(double d) {
        return d == (long) d ? String.valueOf((long) d) : String.valueOf(d);
    }

    private void calculate() {
        if (op.isEmpty()) return;
        double second = value();
        double result = 0;
        switch (op) {
            case "+": result = first + second; break;
            case "-": result = first - second; break;
            case "*": result = first * second; break;
            case "/":
                if (second == 0) {
                    screen.setText("Error");
                    op = "";
                    newNumber = true;
                    return;
                }
                result = first / second;
                break;
        }
        screen.setText(fmt(result));
        first = result;
    }

    private void press(String k) {
        if (screen.getText().equals("Error") && !k.equals("C")) {
            screen.setText("0");
        }
        switch (k) {
            case "C":
                screen.setText("0");
                first = 0;
                op = "";
                newNumber = true;
                break;
            case "DEL":
                String t = screen.getText();
                screen.setText(t.length() > 1 ? t.substring(0, t.length() - 1) : "0");
                break;
            case "%":
                screen.setText(fmt(value() / 100));
                newNumber = true;
                break;
            case "+/-":
                screen.setText(fmt(-value()));
                break;
            case "+": case "-": case "*": case "/":
                calculate();
                if (!screen.getText().equals("Error")) {
                    first = value();
                    op = k;
                }
                newNumber = true;
                break;
            case "=":
                calculate();
                op = "";
                newNumber = true;
                break;
            default: // digits and dot
                String cur = screen.getText();
                if (newNumber) {
                    screen.setText(k.equals(".") ? "0." : k);
                    newNumber = false;
                } else if (k.equals(".")) {
                    if (!cur.contains(".")) screen.setText(cur + ".");
                } else if (cur.equals("0")) {
                    screen.setText(k);
                } else {
                    screen.setText(cur + k);
                }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().setVisible(true));
    }
              }
