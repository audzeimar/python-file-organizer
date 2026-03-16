
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankApp().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame("Bank App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JLabel headerLabel = new JLabel("Welcome to the Bank Application", JLabel.CENTER);
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 2, 10, 10));

        JButton employeeButton = new JButton("Employee");
        JButton userButton = new JButton("User");

        buttonPanel.add(employeeButton);
        buttonPanel.add(userButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        employeeButton.addActionListener(e -> showEmployeeMenu(frame));
//        userButton.addActionListener(e -> showUserMenu(frame));

        userButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                UserMenu userMenu = new UserMenu();
                userMenu.setVisible(true);
            }
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    private void showUserMenu(JFrame frame) {
        UserMenu userMenu = new UserMenu();
        frame.add(userMenu);

        frame.getContentPane().removeAll();
//
//        JPanel mainPanel = new JPanel();
//        mainPanel.setLayout(new BorderLayout());
//
//        JLabel headerLabel = new JLabel("User Menu", JLabel.CENTER);
//        mainPanel.add(headerLabel, BorderLayout.NORTH);
//
//        JPanel buttonPanel = new JPanel();
//        buttonPanel.setLayout(new GridLayout(4,2, 10,10));
//
//        JButton viewDetailsButton = new JButton("View Account Details");
//        JButton depositButton = new JButton("Deposit Money");
//        JButton withdrawButton = new JButton("Withdraw Money");
//        JButton backButton = new JButton("Back");
//
//        buttonPanel.add(viewDetailsButton);
//        buttonPanel.add(depositButton);
//        buttonPanel.add(withdrawButton);
//        buttonPanel.add(backButton);
//
//        mainPanel.add(buttonPanel, BorderLayout.CENTER);
//
//        viewDetailsButton.addActionListener(e -> openViewDetails());
//        depositButton.addActionListener(e -> openDepositDialog());
//        withdrawButton.addActionListener(e -> openWithdrawDialog());
//        backButton.addActionListener(e -> createAndShowGUI());
//
//        frame.add(mainPanel);
//        frame.revalidate();
//        frame.repaint();
    }

    private void openViewDetails() {
        JTextField accountIDField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(1,2));
        panel.add(new JLabel("Account ID:"));
        panel.add(accountIDField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Account Details", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String accountID = accountIDField.getText();

            System.out.println("Details for account:: " + accountID);
            JOptionPane.showMessageDialog(null, "Account Details:\n[Mock Details for Account ID: " + accountID + "]", "Account Details", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void openDepositDialog() {
        JTextField accountIdField = new JTextField(15);
        JTextField amountField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Account ID:"));
        panel.add(accountIdField);
        panel.add(new JLabel("Amount to Deposit:"));
        panel.add(amountField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Deposit Money", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String accountId = accountIdField.getText();
            String amount = amountField.getText();


            System.out.println("Depositing " + amount + " to account: " + accountId);
            JOptionPane.showMessageDialog(null, "Amount deposited successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void openWithdrawDialog() {
        JTextField accountIdField = new JTextField(15);
        JTextField amountField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Account ID:"));
        panel.add(accountIdField);
        panel.add(new JLabel("Amount to Withdraw:"));
        panel.add(amountField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Withdraw Money", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String accountId = accountIdField.getText();
            String amount = amountField.getText();

            // Integracja z logiką aplikacji
            System.out.println("Withdrawing " + amount + " from account: " + accountId);
            JOptionPane.showMessageDialog(null, "Amount withdrawn successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void showEmployeeMenu(JFrame frame) {
        frame.getContentPane().removeAll();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JLabel headerLabel = new JLabel("Employee Menu", JLabel.CENTER);
        mainPanel.add(headerLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4,2, 10,10));

        JButton createAccountButton = new JButton("Create Account");
        JButton viewAllAccountsButton = new JButton("View All Accounts");
        JButton backButton = new JButton("Back");

        buttonPanel.add(createAccountButton);
        buttonPanel.add(viewAllAccountsButton);
        buttonPanel.add(backButton);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        createAccountButton.addActionListener(e -> openCreateAccountDialog());
        viewAllAccountsButton.addActionListener(e -> openViewAllAccountsDialog());
        backButton.addActionListener(e -> createAndShowGUI());

        frame.add(mainPanel);
        frame.revalidate();
        frame.repaint();
    }

    private void openCreateAccountDialog() {
        JTextField accountNameField = new JTextField(15);
        JTextField accountTypeField = new JTextField(15);
        JTextField initialDepositField = new JTextField(15);

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("Account Name:"));
        panel.add(accountNameField);
        panel.add(new JLabel("Account Type:"));
        panel.add(accountTypeField);
        panel.add(new JLabel("Initial Deposit:"));
        panel.add(initialDepositField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Create Account", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String accountName = accountNameField.getText();
            String accountType = accountTypeField.getText();
            String initialDeposit = initialDepositField.getText();

            // Integracja z logiką aplikacji
            System.out.println("Creating account: " + accountName + ", Type: " + accountType + ", Deposit: " + initialDeposit);
            JOptionPane.showMessageDialog(null, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void openViewAllAccountsDialog() {

        JOptionPane.showMessageDialog(null, "All Accounts:\n[Mock Account 1]\n[Mock Account 2]", "View All Accounts", JOptionPane.INFORMATION_MESSAGE);
    }
}
