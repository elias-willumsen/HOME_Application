package no.ntnu.idatx1005.demo.data;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    void testGetAndSetUserId() {
        User user = new User();
        user.setUserId(1);
        assertEquals(1, user.getUserId());
    }

    @Test
    void testGetAndSetUsername() {
        User user = new User();
        user.setUsername("testuser");
        assertEquals("testuser", user.getUsername());
    }

    @Test
    void testGetAndSetPassword() {
        User user = new User();
        user.setPassword("password123");
        assertEquals("password123", user.getPassword());
    }

    @Test
    void testGetAndSetSalt() {
        User user = new User();
        byte[] salt = {1, 2, 3, 4};
        user.setSalt(salt);
        assertArrayEquals(salt, user.getSalt());
    }

    @Test
    void testEquals() {
        User user1 = new User(1, "user1", "password1", new byte[]{1, 2, 3});
        User user2 = new User(1, "user2", "password2", new byte[]{4, 5, 6});
        assertEquals(user1, user2);
    }

    @Test
    void testNotEquals() {
        User user1 = new User(1, "user1", "password1", new byte[]{1, 2, 3});
        User user2 = new User(2, "user2", "password2", new byte[]{4, 5, 6});
        assertNotEquals(user1, user2);
    }

    @Test
    void testHashCode() {
        User user1 = new User(1, "user1", "password1", new byte[]{1, 2, 3});
        User user2 = new User(1, "user2", "password2", new byte[]{4, 5, 6});
        assertEquals(user1.hashCode(), user2.hashCode());
    }
}