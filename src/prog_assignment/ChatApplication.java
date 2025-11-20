package prog_assignment;

import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;
import java.util.ArrayList;

public class ChatApplication extends JFrame {
    private Login user;
    private Messages messagesSystem;
    private MessagingSystem advancedMessaging;
    private ArrayList<String> messages;
    private JTextArea txtMessageArea;
    private JTextField txtRecipient, txtMessage;
    private JButton btnSend, btnShowMessages, btnQuit, btnAdvancedFeatures;
    
    public ChatApplication(Login user) {
        this.user = user;
        this.messages = new ArrayList<>();
        this.messagesSystem = new Messages();
        this.advancedMessaging = new MessagingSystem();
        
        setTitle("QuickChat - Welcome " + user.getFullName());
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Title
        JLabel lblTitle = new JLabel("Welcome to QuickChat - " + user.getFullName(), JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);
        
        // Center - Message area
        txtMessageArea = new JTextArea();
        txtMessageArea.setEditable(false);
        txtMessageArea.setBackground(new Color(240, 240, 240));
        JScrollPane scrollPane = new JScrollPane(txtMessageArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // South - Input panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        inputPanel.add(new JLabel("Recipient Phone:"));
        txtRecipient = new JTextField();
        inputPanel.add(txtRecipient);
        
        inputPanel.add(new JLabel("Message:"));
        txtMessage = new JTextField();
        inputPanel.add(txtMessage);
        
        btnSend = new JButton("Send Message");
        inputPanel.add(btnSend);
        
        add(inputPanel, BorderLayout.SOUTH);
        
        // East - Menu panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnShowMessages = new JButton("Show Recent Messages");
        btnAdvancedFeatures = new JButton("Advanced Features");
        btnQuit = new JButton("Quit");
        
        menuPanel.add(btnShowMessages);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnAdvancedFeatures);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnQuit);
        
        add(menuPanel, BorderLayout.EAST);
        
        // Event handlers
        btnSend.addActionListener(e -> sendMessage());
        btnShowMessages.addActionListener(e -> showRecentMessages());
        btnAdvancedFeatures.addActionListener(e -> showAdvancedFeatures());
        btnQuit.addActionListener(e -> System.exit(0));
        
        txtMessageArea.setText("Welcome " + user.getFullName() + " to QuickChat!\n\n" +
                             "You can now send messages to your contacts.\n" +
                             "Recent messages will be displayed here.\n\n");
    }
    
    private void sendMessage() {
        String recipient = txtRecipient.getText().trim();
        String messageText = txtMessage.getText().trim();
        
        if (recipient.isEmpty() || messageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both recipient and message!");
            return;
        }
        
        // Use Messages system to send message
        messagesSystem.sendMessage(messageText);
        
        // Create message string for display
        String message = "To: " + recipient + " | Message: " + messageText + " | Status: Sent ✓";
        messages.add(message);
        
        // Update message area
        txtMessageArea.append("Sent to " + recipient + ": " + messageText + "\n");
        
        // Clear input fields
        txtRecipient.setText("");
        txtMessage.setText("");
    }
    
    private void showRecentMessages() {
        if (messages.isEmpty()) {
            txtMessageArea.setText("No messages sent yet.\n");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Recent Messages ===\n\n");
            
            for (int i = 0; i < messages.size(); i++) {
                sb.append((i + 1) + ". " + messages.get(i) + "\n");
            }
            
            txtMessageArea.setText(sb.toString());
        }
    }
    
    private void showAdvancedFeatures() {
        // Create a dialog with advanced messaging features
        String[] options = {
            "Run Unit Tests", 
            "Display Message Report", 
            "Search by Recipient", 
            "Find Longest Message",
            "Cancel"
        };
        
        int choice = JOptionPane.showOptionDialog(this,
            "Advanced Messaging Features",
            "Advanced Options",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            options,
            options[0]);
        
        switch (choice) {
            case 0: // Run Unit Tests
                runUnitTests();
                break;
            case 1: // Display Report
                displayMessageReport();
                break;
            case 2: // Search by Recipient
                searchByRecipient();
                break;
            case 3: // Find Longest Message
                findLongestMessage();
                break;
        }
    }
    
    private void runUnitTests() {
        // Run the unit tests from MessagingSystem
        advancedMessaging.runAllTests();
        JOptionPane.showMessageDialog(this, 
            "Unit tests completed! Check console for results.", 
            "Tests Complete", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void displayMessageReport() {
        // Display the report in a dialog
        JTextArea reportArea = new JTextArea(20, 50);
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        // Capture the report output
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;
        System.setOut(ps);
        
        advancedMessaging.displayReport();
        
        System.out.flush();
        System.setOut(old);
        reportArea.setText(baos.toString());
        
        JScrollPane scrollPane = new JScrollPane(reportArea);
        JOptionPane.showMessageDialog(this, scrollPane, "Message Report", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void searchByRecipient() {
        String recipient = JOptionPane.showInputDialog(this, "Enter recipient phone number:");
        if (recipient != null && !recipient.trim().isEmpty()) {
            java.util.List<String> messages = advancedMessaging.searchByRecipient(recipient.trim());
            
            if (messages.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No messages found for recipient: " + recipient);
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Messages for ").append(recipient).append(":\n\n");
                for (String msg : messages) {
                    sb.append("• ").append(msg).append("\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString(), "Search Results", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void findLongestMessage() {
        String longestMessage = advancedMessaging.displayLongestMessage();
        JOptionPane.showMessageDialog(this, 
            "Longest Message:\n\n" + longestMessage, 
            "Longest Message", 
            JOptionPane.INFORMATION_MESSAGE);
    }
}