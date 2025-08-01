package com.firstjunit;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AuthServiceTest {

    @Test
    void testValidLogin() {
        AuthService auth = new AuthService();
        assertTrue(auth.validateLogin("admin", "password123"));
    }

    @Test
    void testInvalidLogin() {
        AuthService auth = new AuthService();
        assertFalse(auth.validateLogin("user", "wrongpass"));
    }

    @Test
    void testEmptyUsernameOrPassword() {
        AuthService auth = new AuthService();
        assertFalse(auth.validateLogin("", "password123"));
        assertFalse(auth.validateLogin("admin", ""));
    }

    @Test
    void testNullUsernameOrPassword() {
        AuthService auth = new AuthService();
        assertFalse(auth.validateLogin(null, "password123"));
        assertFalse(auth.validateLogin("admin", null));
    }
}

