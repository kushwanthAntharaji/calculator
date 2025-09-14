package calculator;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1, num2, result;
    private String operator;
    private boolean operatorPressed = false;
    
    public Calculator() {
        setTitle("Basic Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents();
        setVisible(true);
    }
    
    private void initializeComponents() {
        // Create display field
        display = new JTextField("0");
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setEditable(false);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button labels
        String[] buttonLabels = {
            "C", "±", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "="
        };
        
        // Create and add buttons
        for (int i = 0; i < buttonLabels.length; i++) {
            JButton button = new JButton(buttonLabels[i]);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.addActionListener(this);
            
            // Special formatting for different button types
            if (buttonLabels[i].matches("[0-9.]")) {
                button.setBackground(new Color(245, 245, 245));
            } else if (buttonLabels[i].matches("[÷×\\-+=]")) {
                button.setBackground(new Color(255, 149, 0));
                button.setForeground(Color.WHITE);
            } else {
                button.setBackground(new Color(165, 165, 165));
                button.setForeground(Color.WHITE);
            }
            
            buttonPanel.add(button);
            
            // Add extra space for 0 button
            if (i == buttonLabels.length - 3) { // Before "0"
                buttonPanel.add(new JLabel()); // Empty space
            }
        }
        
        // Layout
        setLayout(new BorderLayout());
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        try {
            if (command.matches("[0-9]")) {
                handleNumberInput(command);
            } else if (command.equals(".")) {
                handleDecimalInput();
            } else if (command.matches("[÷×\\-+]")) {
                handleOperatorInput(command);
            } else if (command.equals("=")) {
                handleEqualsInput();
            } else if (command.equals("C")) {
                handleClearInput();
            } else if (command.equals("±")) {
                handleSignChange();
            } else if (command.equals("%")) {
                handlePercentage();
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }
    
    private void handleNumberInput(String number) {
        if (display.getText().equals("0") || operatorPressed) {
            display.setText(number);
            operatorPressed = false;
        } else {
            display.setText(display.getText() + number);
        }
    }
    
    private void handleDecimalInput() {
        if (operatorPressed) {
            display.setText("0.");
            operatorPressed = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }
    
    private void handleOperatorInput(String op) {
        if (!operatorPressed) {
            if (operator != null && !operatorPressed) {
                handleEqualsInput();
            }
            num1 = Double.parseDouble(display.getText());
        }
        operator = op;
        operatorPressed = true;
    }
    
    private void handleEqualsInput() {
        if (operator != null && !operatorPressed) {
            num2 = Double.parseDouble(display.getText());
            
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "×":
                    result = num1 * num2;
                    break;
                case "÷":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }
            
            // Format result to avoid unnecessary decimals
            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                display.setText(String.valueOf(result));
            }
            
            operator = null;
            operatorPressed = true;
        }
    }
    
    private void handleClearInput() {
        display.setText("0");
        num1 = num2 = result = 0;
        operator = null;
        operatorPressed = false;
    }
    
    private void handleSignChange() {
        double current = Double.parseDouble(display.getText());
        current = -current;
        if (current == (long) current) {
            display.setText(String.valueOf((long) current));
        } else {
            display.setText(String.valueOf(current));
        }
    }
    
    private void handlePercentage() {
        double current = Double.parseDouble(display.getText());
        current = current / 100;
        if (current == (long) current) {
            display.setText(String.valueOf((long) current));
        } else {
            display.setText(String.valueOf(current));
        }
    }
    
    public static void main(String[] args) {
        // Set look and feel to system default
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Create calculator instance
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
