package model;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class TestUsers {
    private Users users;
    private User user1;
    private User user2;

    @BeforeEach
    void runBefore() {
        user1 = new User("bob", "bob123");
        user2 = new User("bill", "bill456");

    }

    @Test
    void testConstructor() {
        assertEquals(0, users.getUsers().size());
    }

    @Test
    void testAddUser() {
        assertEquals(0, users.getUsers().size());
        users.addUser(user1);
        assertEquals(1, users.getUsers().size());
        assertEquals(user1, users.getUsers().get(0));

        users.addUser(user2);
        assertEquals(2, users.getUsers().size());
        assertEquals(user1, users.getUsers().get(1));
    }

    @Test
    void testAuthenticateUser() {
        assertTrue(users.authenticateUser("bob", "bob123"));
        assertFalse(users.authenticateUser("bob", "bob1234"));
        assertFalse(users.authenticateUser("Bob", "bob123"));
    }

    @Test
    void testToJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("users", users);

        assertEquals(jsonObject.getJSONArray("users").toList(), users.toJson().getJSONArray("users").toList());
    }

}
