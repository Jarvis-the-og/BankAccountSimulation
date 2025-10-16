// BankAccount.java
// A Swing-based Bank Account Management System
// Author: Rishabh Dev
// Date: October 2025

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankAccount extends JFrame implements ActionListener {
    private JTextField nameField, amountField;
    private JLabel balanceLabel;
    private JButton depositBtn, withdrawBtn, checkBtn, resetBtn;

    private String accountHolder;
    private double balance = 0.0;

    public BankAccount() {
        setTitle("🏦 Bank Account Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Heading
        JLabel title = new JLabel("Bank Account Management System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(title, BorderLayout.NORTH);

        // Center Panel (Inputs)
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(4, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        centerPanel.add(new JLabel("Account Holder Name:"));
        nameField = new JTextField();
        centerPanel.add(nameField);

        centerPanel.add(new JLabel("Amount (₹):"));
        amountField = new JTextField();
        centerPanel.add(amountField);

        centerPanel.add(new JLabel("Current Balance (₹):"));
        balanceLabel = new JLabel("0.0");
        balanceLabel.setFont(new Font("Consolas", Font.BOLD, 16));
        centerPanel.add(balanceLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Buttons Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new GridLayout(1, 4, 10, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 20, 30));

        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");
        checkBtn = new JButton("Check Balance");
        resetBtn = new JButton("Reset");

        Font btnFont = new Font("Segoe UI", Font.BOLD, 13);
        depositBtn.setFont(btnFont);
        withdrawBtn.setFont(btnFont);
        checkBtn.setFont(btnFont);
        resetBtn.setFont(btnFont);

        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);
        checkBtn.addActionListener(this);
        resetBtn.addActionListener(this);

        btnPanel.add(depositBtn);
        btnPanel.add(withdrawBtn);
        btnPanel.add(checkBtn);
        btnPanel.add(resetBtn);

        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            accountHolder = nameField.getText().trim();
            if (accountHolder.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter account holder name first!");
                return;
            }

            if (e.getSource() == depositBtn) {
                double amt = Double.parseDouble(amountField.getText());
                if (amt > 0) {
                    balance += amt;
                    balanceLabel.setText(String.format("%.2f", balance));
                    JOptionPane.showMessageDialog(this, "₹" + amt + " deposited successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Enter a valid amount!");
                }

            } else if (e.getSource() == withdrawBtn) {
                double amt = Double.parseDouble(amountField.getText());
                if (amt > 0 && amt <= balance) {
                    balance -= amt;
                    balanceLabel.setText(String.format("%.2f", balance));
                    JOptionPane.showMessageDialog(this, "₹" + amt + " withdrawn successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid or insufficient balance!");
                }

            } else if (e.getSource() == checkBtn) {
                JOptionPane.showMessageDialog(this, "Current balance: ₹" + balance);

            } else if (e.getSource() == resetBtn) {
                nameField.setText("");
                amountField.setText("");
                balanceLabel.setText("0.0");
                balance = 0.0;
                JOptionPane.showMessageDialog(this, "Account reset successfully!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankAccount());
    }
}
