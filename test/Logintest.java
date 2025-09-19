/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package registration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    @Test
    public void testValidUsername() {
        assertTrue(Login.checkUserName("kyl_1"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(Login.checkUserName("Kyle!!!!"));
    }

    @Test
    public void testValidPassword() {
        assertTrue(Login.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testInvalidPassword() {
        assertFalse(Login.checkPasswordComplexity("password"));
    }

    @Test
    public void testValidCellNumber() {
        assertTrue(Login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testInvalidCellNumber() {
        assertFalse(Login.checkCellPhoneNumber("0896653"));
    }

    @Test
    public void testRegisterUserSuccess() {
        String result = Login.registerUser("John", "Doe", "kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertEquals("Welcome John, Doe it is great to see you", result);
    }

    @Test
    public void testRegisterUserInvalidUsername() {
        String result = Login.registerUser("John", "Doe", "Kyle!!!!",
