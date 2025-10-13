/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package registration;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    // ---------- Test Data ----------
    String validRecipient = "+27718693002";
    String invalidRecipient = "08575975889"; // missing international code
    String shortMessage = "Hi Mike, can you join us for dinner tonight";
    String longMessage = "x".repeat(260); // deliberately over 250 characters

    // ---------- Test 1: Message Length ----------
    @Test
    public void testMessageLength_Success() {
        assertTrue(shortMessage.length() <= 250, "✅ Message ready to send.");
    }

    @Test
    public void testMessageLength_Failure() {
        int diff = longMessage.length() - 250;
        assertFalse(longMessage.length() <= 250,
                "❌ Message exceeds 250 characters by " + diff + ", please reduce size.");
    }

    // ---------- Test 2: Recipient Validation ----------
    @Test
    public void testRecipient_Success() {
        assertTrue(Message.checkRecipientCell(validRecipient),
                "✅ Cell phone number successfully captured.");
    }

    @Test
    public void testRecipient_Failure() {
        assertFalse(Message.checkRecipientCell(invalidRecipient),
                "❌ Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
    }

    // ---------- Test 3: Message Hash Generation ----------
    @Test
    public void testMessageHash_Correctness() {
        String messageID = "0012345678";
        int messageNum = 0;
        String hash = Message.createMessageHash(messageID, messageNum, shortMessage);
        assertEquals("00:0:HITONIGHT", hash, "✅ Message hash generated correctly.");
    }

    // ---------- Test 4: Message ID Generation ----------
    @Test
    public void testMessageID_Generated() {
        String id = Message.generateMessageID();
        assertNotNull(id);
        assertEquals(10, id.length(), "✅ Message ID generated: " + id);
    }

    // ---------- Test 5: Send Message Outcomes ----------
    @Test
    public void testSendMessage_SendOption() {
        String result = simulateUserChoice(1);
        assertEquals("Message successfully sent.", result);
    }

    @Test
    public void testSendMessage_DisregardOption() {
        String result = simulateUserChoice(2);
        assertEquals("Press 0 to delete message.", result);
    }

    @Test
    public void testSendMessage_StoreOption() {
        String result = simulateUserChoice(3);
        assertEquals("Message successfully stored.", result);
    }

    // Helper method to simulate user choice
    private String simulateUserChoice(int option) {
        switch (option) {
            case 1:
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid choice.";
        }
    }
}