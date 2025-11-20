package MessagingSystem;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import java.util.*;
import prog_assignment.MessagingSystem;

public class SimpleMessagingSystemTest {
    private MessagingSystem system;
    
    @Before
    public void setUp() {
        system = new MessagingSystem();
    }
    
    @Test
    public void testSentMessagesContent() {
        // Test 1: Verify sent messages contain expected data
        List<String> sentMessages = system.getSentMessagesContent();
        assertTrue("Should contain 'Did you get the cake?'", 
                  sentMessages.contains("Did you get the cake?"));
        assertTrue("Should contain 'It is dinner time!'", 
                  sentMessages.contains("It is dinner time!"));
        assertEquals("Should have exactly 2 sent messages", 2, sentMessages.size());
    }
    
    @Test
    public void testSearchByRecipient() {
        // Test 4: Search for messages by recipient
        List<String> messages = system.searchByRecipient("+27838884567");
        assertEquals("Should find 2 messages for recipient", 2, messages.size());
        assertTrue("Should contain stored message", 
                  messages.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue("Should contain second stored message", 
                  messages.contains("Ok, I am leaving without you."));
    }
    
    @Test
    public void testDeleteByHash() {
        // Test 5: Delete message by hash
        String result = system.deleteByHash("Where are you? You are late! I have asked you to be on time.");
        assertEquals("Should return success message", 
                    "Message \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.", 
                    result);
    }
    
    @Test
    public void testDisplayMethods() {
        // Test that display methods don't throw exceptions
        system.displayLongestMessage();
        system.displayReport();
        system.displaySendersRecipients();
       
        
        
    }
}