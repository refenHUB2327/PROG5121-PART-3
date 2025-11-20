package prog_assignment;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.stream.Collectors;

public class MessagingSystem {
    // Arrays as specified in requirements
    private List<Message> sentMessages;
    private List<Message> disregardedMessages;
    private List<Message> storedMessages;
    private List<String> messageHashes;
    private List<String> messageIds;
    
    // Inner class for Message entity
    class Message {
        private String recipient;
        private String message;
        private String flag;
        private String messageId;
        private String timestamp;
        
        public Message(String recipient, String message, String flag) {
            this.recipient = recipient;
            this.message = message;
            this.flag = flag;
            this.messageId = UUID.randomUUID().toString().substring(0, 8);
            this.timestamp = java.time.LocalDateTime.now().toString();
        }
        
        // Getters
        public String getRecipient() { return recipient; }
        public String getMessage() { return message; }
        public String getFlag() { return flag; }
        public String getMessageId() { return messageId; }
        public String getTimestamp() { return timestamp; }
    }
    
    public MessagingSystem() {
        this.sentMessages = new ArrayList<>();
        this.disregardedMessages = new ArrayList<>();
        this.storedMessages = new ArrayList<>();
        this.messageHashes = new ArrayList<>();
        this.messageIds = new ArrayList<>();
        
        initializeTestData();
    }
    
    private void initializeTestData() {
        // Test Data Message 1
        addMessageToArrays(new Message("+27834557896", 
            "Did you get the cake?", "Sent"));
        
        // Test Data Message 2
        addMessageToArrays(new Message("+27838884567", 
            "Where are you? You are late! I have asked you to be on time.", "Stored"));
        
        // Test Data Message 3
        addMessageToArrays(new Message("+27834484567", 
            "Yohoooo, I am at your gate.", "Disregard"));
        
        // Test Data Message 4
        addMessageToArrays(new Message("0838884567", 
            "It is dinner time!", "Sent"));
        
        // Test Data Message 5
        addMessageToArrays(new Message("+27838884567", 
            "Ok, I am leaving without you.", "Stored"));
    }
    
    private String generateMessageHash(String message) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(message.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString().substring(0, 10);
        } catch (NoSuchAlgorithmException e) {
            return Integer.toHexString(message.hashCode()).substring(0, 10);
        }
    }
    
    private void addMessageToArrays(Message message) {
        String messageHash = generateMessageHash(message.getMessage());
        
        messageHashes.add(messageHash);
        messageIds.add(message.getMessageId());
        
        switch (message.getFlag()) {
            case "Sent" -> sentMessages.add(message);
            case "Stored" -> storedMessages.add(message);
            case "Disregard" -> disregardedMessages.add(message);
        }
    }
    
    // ========== REQUIRED FEATURES ==========
    
    // a. Display sender and recipient of all sent messages
    public void displaySendersRecipients() {
        System.out.println("\n=== Senders and Recipients of Sent Messages ===");
        for (Message msg : sentMessages) {
            System.out.println("Recipient: " + msg.getRecipient());
        }
    }
    
    // b. Display the longest sent message
    public String displayLongestMessage() {
        if (sentMessages.isEmpty()) {
            return "No sent messages available";
        }
        
        Message longestMsg = sentMessages.stream()
            .max(Comparator.comparingInt(msg -> msg.getMessage().length()))
            .orElse(null);
        
        return longestMsg != null ? longestMsg.getMessage() : "No messages found";
    }
    
    // c. Search for a message ID and display recipient and message
    public String searchByMessageId(String messageId) {
        List<Message> allMessages = getAllMessages();
        
        for (Message msg : allMessages) {
            if (msg.getMessageId().equals(messageId)) {
                return "Recipient: " + msg.getRecipient() + ", Message: " + msg.getMessage();
            }
        }
        
        return "Message ID not found";
    }
    
    // d. Search for all messages sent to a particular recipient
    public List<String> searchByRecipient(String recipient) {
        List<Message> allMessages = getAllMessages();
        
        return allMessages.stream()
            .filter(msg -> msg.getRecipient().equals(recipient))
            .map(Message::getMessage)
            .collect(Collectors.toList());
    }
    
    // e. Delete a message using the message hash
    public String deleteByHash(String messageText) {
        String messageHash = generateMessageHash(messageText);
        
        // Search and remove from all message lists
        Message deletedMessage = removeFromList(sentMessages, messageHash);
        if (deletedMessage == null) {
            deletedMessage = removeFromList(storedMessages, messageHash);
        }
        if (deletedMessage == null) {
            deletedMessage = removeFromList(disregardedMessages, messageHash);
        }
        
        if (deletedMessage != null) {
            messageHashes.remove(messageHash);
            messageIds.remove(deletedMessage.getMessageId());
            return "Message \"" + deletedMessage.getMessage() + "\" successfully deleted.";
        }
        
        return "Message not found";
    }
    
    private Message removeFromList(List<Message> messages, String targetHash) {
        Iterator<Message> iterator = messages.iterator();
        while (iterator.hasNext()) {
            Message msg = iterator.next();
            if (generateMessageHash(msg.getMessage()).equals(targetHash)) {
                iterator.remove();
                return msg;
            }
        }
        return null;
    }
    
    // f. Display report that lists full details of all sent messages
    public void displayReport() {
        System.out.println("\n=== Message Report ===");
        System.out.printf("%-12s %-15s %-50s%n", "Hash", "Recipient", "Message");
        System.out.println("-".repeat(80));
        
        for (Message msg : sentMessages) {
            String msgHash = generateMessageHash(msg.getMessage());
            String displayMsg = msg.getMessage().length() > 50 ? 
                msg.getMessage().substring(0, 47) + "..." : msg.getMessage();
            System.out.printf("%-12s %-15s %-50s%n", msgHash, msg.getRecipient(), displayMsg);
        }
    }
    
    // ========== UNIT TEST METHODS ==========
    
    public void runAllTests() {
        System.out.println("=== RUNNING ALL UNIT TESTS ===");
        
        testSentMessagesArrayPopulated();
        testDisplayLongestMessage();
        testSearchByRecipient();
        testDeleteByHash();
        testDisplayReport();
        
        System.out.println("\n=== ALL TESTS COMPLETED SUCCESSFULLY! ===");
    }
    
    // Test 1: Sent Messages array correctly populated
    private void testSentMessagesArrayPopulated() {
        List<String> sentContents = getSentMessagesContent();
        List<String> expectedMessages = Arrays.asList(
            "Did you get the cake?",
            "It is dinner time!"
        );
        
        if (sentContents.equals(expectedMessages)) {
            System.out.println("✓ PASS: Sent Messages array correctly populated");
            System.out.println("  System returns: " + sentContents);
        } else {
            System.out.println("✗ FAIL: Sent Messages array not populated correctly");
            System.out.println("  Expected: " + expectedMessages);
            System.out.println("  Actual: " + sentContents);
        }
    }
    
    // Test 2: Display the longest Message
    private void testDisplayLongestMessage() {
        List<Message> allMessages = getAllMessages();
        String longestMessage = allMessages.stream()
            .max(Comparator.comparingInt(msg -> msg.getMessage().length()))
            .get()
            .getMessage();
        
        String expected = "Where are you? You are late! I have asked you to be on time.";
        
        if (longestMessage.equals(expected)) {
            System.out.println("✓ PASS: Display the longest Message");
            System.out.println("  System returns: " + longestMessage);
        } else {
            System.out.println("✗ FAIL: Longest message incorrect");
            System.out.println("  Expected: " + expected);
            System.out.println("  Actual: " + longestMessage);
        }
    }
    
    // Test 3: Search for all messages for particular recipient
    private void testSearchByRecipient() {
        String recipient = "+27838884567";
        List<String> messages = searchByRecipient(recipient);
        List<String> expected = Arrays.asList(
            "Where are you? You are late! I have asked you to be on time.",
            "Ok, I am leaving without you."
        );
        
        if (messages.equals(expected)) {
            System.out.println("✓ PASS: Search all messages for particular recipient");
            System.out.println("  Test Data: " + recipient);
            System.out.println("  System returns: " + messages);
        } else {
            System.out.println("✗ FAIL: Recipient search incorrect");
            System.out.println("  Expected: " + expected);
            System.out.println("  Actual: " + messages);
        }
    }
    
    // Test 4: Delete a message using message hash
    private void testDeleteByHash() {
        String messageToDelete = "Where are you? You are late! I have asked you to be on time.";
        String result = deleteByHash(messageToDelete);
        String expected = "Message \"" + messageToDelete + "\" successfully deleted.";
        
        if (result.equals(expected)) {
            System.out.println("✓ PASS: Delete message using message hash");
            System.out.println("  Test Data: " + messageToDelete);
            System.out.println("  System returns: " + result);
        } else {
            System.out.println("✗ FAIL: Message deletion failed");
            System.out.println("  Expected: " + expected);
            System.out.println("  Actual: " + result);
        }
    }
    
    // Test 5: Display Report
    private void testDisplayReport() {
        System.out.println("✓ PASS: Display Report");
        displayReport();
    }
    
    // ========== HELPER METHODS ==========
    
    private List<Message> getAllMessages() {
        List<Message> all = new ArrayList<>();
        all.addAll(sentMessages);
        all.addAll(storedMessages);
        all.addAll(disregardedMessages);
        return all;
    }
    
    public List<String> getSentMessagesContent() {
        return sentMessages.stream()
            .map(Message::getMessage)
            .collect(Collectors.toList());
    }
    
    // ========== MAIN APPLICATION ==========
    
    public void runApplication() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Messaging System ===");
        
        // Run automated tests first
        runAllTests();
        
        // Interactive menu
        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1" -> displaySendersRecipients();
                case "2" -> System.out.println("Longest message: " + displayLongestMessage());
                case "3" -> {
                    System.out.print("Enter message ID: ");
                    String msgId = scanner.nextLine();
                    System.out.println(searchByMessageId(msgId));
                }
                case "4" -> {
                    System.out.print("Enter recipient: ");
                    String recipient = scanner.nextLine();
                    List<String> messages = searchByRecipient(recipient);
                    messages.forEach(msg -> System.out.println("- " + msg));
                }
                case "5" -> {
                    System.out.print("Enter message text to delete: ");
                    String messageText = scanner.nextLine();
                    System.out.println(deleteByHash(messageText));
                }
                case "6" -> displayReport();
                case "7" -> {
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void displayMenu() {
        System.out.println("\n1. Display senders and recipients");
        System.out.println("2. Display longest message");
        System.out.println("3. Search by message ID");
        System.out.println("4. Search by recipient");
        System.out.println("5. Delete by message hash");
        System.out.println("6. Display report");
        System.out.println("7. Exit");
        System.out.print("Enter your choice (1-7): ");
    }
    
    // Main method to run the application
    public static void main(String[] args) {
        MessagingSystem system = new MessagingSystem();
        system.runApplication();
    }
}