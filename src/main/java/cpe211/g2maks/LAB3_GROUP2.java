package cpe211.g2maks;

// Import Swing
import javax.swing.*;
import java.awt.*;

// Import Kaviyes Utility for Printing
import static kvx.jcandy.Std.printf;
import static kvx.jcandy.Std.clear;
import static kvx.jcandy.Std.delay;
import static kvx.jcandy.Std.newl;

import kvx.jcandy.Flavorful;
import static kvx.jcandy.Flavorful.flavor;

public class LAB3_GROUP2 extends JFrame {
    
    // Necessary Components
    private JTextField inputField;
    private JButton pushButton;
    private JButton popButton;
    private JButton clearButton;
    private JTextArea displayArea;
    private JLabel statusLabel;
    private ArrayStackHandler stack;

    private int FIXEDSTACKSIZE = 8;

    public LAB3_GROUP2() {
        stack = new ArrayStackHandler(FIXEDSTACKSIZE); 
        initializeGUI();
    }
    
    private void initializeGUI() {
        setTitle("Stacks - LAB3 by Group 2");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel inputPanel = createInputPanel();
        JPanel displayPanel = createDisplayPanel();
        JPanel statusPanel = createStatusPanel();

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(displayPanel, BorderLayout.CENTER);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
        
        // Note: Update para safe
        updateDisplay();
    }
    
    // Initialize GUI elements
    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Stack Operations"));

        inputField = new JTextField(20);
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.addActionListener(e -> pushAction()); // Enter to send

        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        pushButton = new JButton("Push");
        pushButton.setFont(new Font("Arial", Font.BOLD, 12));
        pushButton.setBackground(new Color(76, 175, 80));
        pushButton.setForeground(Color.WHITE);
        pushButton.addActionListener(e -> pushAction());
        
        popButton = new JButton("Pop (Undo)");
        popButton.setFont(new Font("Arial", Font.BOLD, 12));
        popButton.setBackground(new Color(244, 67, 54));
        popButton.setForeground(Color.WHITE);
        popButton.addActionListener(e -> popAction());
        
        clearButton = new JButton("Clear All");
        clearButton.setFont(new Font("Arial", Font.BOLD, 12));
        clearButton.setBackground(new Color(255, 152, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.addActionListener(e -> clearAction());
        
        buttonPanel.add(pushButton);
        buttonPanel.add(popButton);
        buttonPanel.add(clearButton);
        
        panel.add(new JLabel("Enter text or number:"), BorderLayout.WEST);
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createDisplayPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Stack Contents (Top to Bottom)"));
        
        displayArea = new JTextArea(10, 30);
        displayArea.setFont(new Font("Courier New", Font.PLAIN, 14));
        displayArea.setEditable(false);
        displayArea.setBackground(new Color(248, 249, 250));
        displayArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String constructedStatusLabel = String.format("\"Ready - Stack is empty (0/\" + FIXEDSTACKSIZE + \")\""); 
        statusLabel = new JLabel(constructedStatusLabel);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        
        panel.add(statusLabel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // GUI essential methods

    private void pushAction() {
        String input = inputField.getText().trim();
        
        if (input.isEmpty()) {
            showMessage("Please enter some text or number!", "Input Required", JOptionPane.WARNING_MESSAGE);
            inputField.requestFocus();
            return;
        }
        
        if (stack.push(input)) {
            inputField.setText("");
            updateDisplay();
            updateStatus("Pushed: \"" + input + "\"");
            inputField.requestFocus();
        } else {
            String stackOverflowMsg = String.format("Cannot add more items because of Stack Overflow.\nMaximum capacity is " + FIXEDSTACKSIZE + " elements.");
            showMessage(stackOverflowMsg, 
                       "Error stack overflow has occured!", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void popAction() {
        String poppedItem = stack.pop();
        
        if (poppedItem != null) {
            updateDisplay();
            updateStatus("Popped (Undo): \"" + poppedItem + "\"");

            showMessage("Undo operation completed!\nRemoved: \"" + poppedItem + "\"", 
                       "Undo Successful", JOptionPane.INFORMATION_MESSAGE);
        } else {
            showMessage("Stack Underflow! No items to remove.\nThe stack is empty.", 
                       "Stack Empty", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearAction() {
        if (!stack.isEmpty()) {
            int result = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to clear all items from the stack?", 
                "Clear Confirmation", JOptionPane.YES_NO_OPTION);
            
            if (result == JOptionPane.YES_OPTION) {
                stack.clear();
                updateDisplay();
                updateStatus("Stack cleared");
            }
        } else {
            showMessage("Stack is already empty!", "Nothing to Clear", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void updateDisplay() {
        StringBuilder display = new StringBuilder();
        
        if (stack.isEmpty()) {
            display.append("Stack is empty\n\n");
            display.append("┌─────────────────┐\n");
            display.append("│      EMPTY      │\n");
            display.append("└─────────────────┘\n");
        } else {
            display.append("Group 2 - Stacks\n\n");
            
            String[] contents = stack.getStackContents();
            
            for (int i = contents.length - 1; i >= 0; i--) {
                if (i == contents.length - 1) {
                    display.append("┌─────────────────┐\n");
                    display.append(String.format("│ %-15s │ ← TOP\n", truncateString(contents[i], 15)));
                } else {
                    display.append(String.format("│ %-15s │\n", truncateString(contents[i], 15)));
                }
                
                if (i > 0) {
                    display.append("├─────────────────┤\n");
                } else {
                    display.append("└─────────────────┘\n");
                }
            }
            
            int emptySlots = 5 - stack.size();
            if (emptySlots > 0) {
                display.append("\nEmpty slots: ").append(emptySlots);
            }
        }
        
        displayArea.setText(display.toString());
        updateStatusLabel();
    }
    
    private String truncateString(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 3) + "...";
    }
    
    private void updateStatusLabel() {
        int size = stack.size();
        String status = String.format("Stack size: %d/%d", size, FIXEDSTACKSIZE);
        
        if (stack.isEmpty()) {
            status += " - Empty";
        } else if (stack.isFull()) {
            status += " - Full";
        }
        
        statusLabel.setText(status);
    }
    
    private void updateStatus(String message) {
        printf("STATUS: %s", message); newl();
    }
    
    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    // Main
    public static void main(String[] args) {
       
        // Initialize Step 1
        clear();
        printf(flavor("Loading", Flavorful.Color.hex("#00aeffff"), Flavorful.Style.bold)); newl(2);

        printf("Laboratory Exercise 3 (Stacks)"); newl(); delay(1500);

        // Load GUI Step 2
        SwingUtilities.invokeLater(() -> {
            new LAB3_GROUP2().setVisible(true);
        });

        // Display Debug Message Step 3
        printf(flavor("Program Loaded! Check the new window.", Flavorful.Color.hex("#1dfc00ff"), Flavorful.Style.bold)); newl(2);
        printf(flavor("DEBUGGER: ", Flavorful.Style.bold)); newl(2);
    }
}
