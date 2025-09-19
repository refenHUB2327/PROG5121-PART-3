import loginAndRegistration.Login;
import static org.junit.Assert.*;
import org.junit.Test;

public class LoginTest {

    Login login = new Login("Kyle", "Smith");

    // -------- assertEquals tests (check system messages) --------
    @Test
    public void testCorrectUsernameMessage() {
        String result = login.checkUserName("kyl_1");
        assertEquals("Welcome Kyle Smith it is great to see you.", result);
    }

    @Test
    public void testIncorrectUsernameMessage() {
        String result = login.checkUserName("kyle!!!!!!!");
        assertEquals(
            "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.",
            result
        );
    }

    @Test
    public void testCorrectPasswordMessage() {
        String result = login.checkPasswordComplexity("Ch&&sec@ke99!");
        assertEquals("Password successfully captured.", result);
    }

    @Test
    public void testIncorrectPasswordMessage() {
        String result = login.checkPasswordComplexity("password");
        assertEquals(
            "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.",
            result
        );
    }

    @Test
    public void testCorrectCellphoneMessage() {
        String result = login.checkCellPhoneNumber("+27838968976");
        assertEquals("Cell number successfully captured.", result);
    }

    @Test
    public void testIncorrectCellphoneMessage() {
        String result = login.checkCellPhoneNumber("08966553");
        assertEquals(
            "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.",
            result
        );
    }

    // -------- assertTrue / assertFalse tests (boolean results) --------
    @Test
    public void testLoginSuccess() {
        assertTrue(login.login("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFail() {
        assertFalse(login.login("kyle!!!!", "password"));
    }

    @Test
    public void testUserNameValid() {
        assertTrue(login.isUserNameValid("kyl_1"));
    }

    @Test
    public void testUserNameInvalid() {
        assertFalse(login.isUserNameValid("kyle!!!!!!!"));
    }

    @Test
    public void testPasswordValid() {
        assertTrue(login.isPasswordValid("Ch&&sec@ke99!"));
    }

    @Test
    public void testPasswordInvalid() {
        assertFalse(login.isPasswordValid("password"));
    }

    @Test
    public void testCellPhoneValid() {
        assertTrue(login.isCellPhoneValid("+27838968976"));
    }

    @Test
    public void testCellPhoneInvalid() {
        assertFalse(login.isCellPhoneValid("08966553"));
    }
}