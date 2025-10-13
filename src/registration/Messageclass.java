/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package registration;


import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;


public class Message {

    private static final List<String> sentMessages = new ArrayList<>();

    // ✅ Valid recipient number check
    public static boolean checkRecipientCell(String recipientCell) {
        return recipientCell.matches("\\+27\\d{9}");
    }

    // ✅ Generate random message ID
    public static String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + (long) (rand.nextDouble() * 9000000000L);
        return String.valueOf(id);
    }

    // ✅ Create a message hash
    public static String createMessageHash(String messageID, int msgNumber, String messageText) {
        String[] words = messageText.trim().split(" ");
        String firstWord = (words.length > 0) ? words[0] : "";
        String lastWord = (words.length > 1) ? words[words.length - 1] : firstWord;
        return (messageID.substring(0, 2) + ":" + msgNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    // ✅ Store messages in JSON file
    @SuppressWarnings("unchecked")
    public static void storeMessage(String messageDetails) {
        JSONArray jsonArray = new JSONArray();
        JSONObject msgObject = new JSONObject();
        msgObject.put("Message", messageDetails);
        jsonArray.add(msgObject);

        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write(jsonArray.toJSONString());
            file.write(System.lineSeparator());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving JSON: " + e.getMessage());
        }
    }

    // ✅ Send or store messages with JOptionPane
    public static void startMessaging() {
        int total = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send?"));

        for (int i = 0; i < total; i++) {
            String recipient = JOptionPane.showInputDialog("Enter recipient (+27xxxxxxxxx):");
            if (!checkRecipientCell(recipient)) {
                JOptionPane.showMessageDialog(null, "Invalid recipient number!");
                i--;
                continue;
            }

            String messageText = JOptionPane.showInputDialog("Enter your message (max 250 chars):");
            if (messageText.length() > 250) {
                JOptionPane.showMessageDialog(null, "Please enter a shorter message.");
                i--;
                continue;
            }

            String id = generateMessageID();
            String hash = createMessageHash(id, i + 1, messageText);
            String details = "Message ID: " + id + "\nMessage Hash: " + hash +
                    "\nRecipient: " + recipient + "\nMessage: " + messageText;

            int option = JOptionPane.showConfirmDialog(null, details + "\n\nSend this message?", "Send Message", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                sentMessages.add(details);
                JOptionPane.showMessageDialog(null, "✅ Message Sent!");
            } else {
                storeMessage(details);
                JOptionPane.showMessageDialog(null, "💾 Message Stored!");
            }
        }

        JOptionPane.showMessageDialog(null, "You sent " + sentMessages.size() + " messages. Goodbye!");
    }

    private static class JSONArray {

        public JSONArray() {
        }

        private void add(JSONObject msgObject) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private char[] toJSONString() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

    private static class JSONObject {

        public JSONObject() {
        }

        private void put(String message, String messageDetails) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}