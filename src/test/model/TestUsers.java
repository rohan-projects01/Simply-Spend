package model;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

//import org.json.JSONArray;
//import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

@ExcludeFromJacocoGeneratedReport
public class TestUsers {
    private Users users;
    private User user1;
    private User user2;
    private List<User> list;

    @BeforeEach
    void runBefore() {
        users = new Users();
        user1 = new User("bob", "bob123");
        user2 = new User("bill", "bill456");

        user1.setBudget(new Budget(1.0));

        list = new ArrayList<>();
        list.add(user1);
        list.add(user2);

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
        assertEquals(user2, users.getUsers().get(1));
    }

    @Test
    void testAuthenticateUser() {
        users.addUser(user1);
        users.addUser(user2);
        assertTrue(users.authenticateUser("bob", "bob123"));
        assertFalse(users.authenticateUser("bob", "bob1234"));
        assertFalse(users.authenticateUser("Bob", "bob123"));
    }

    @Test
    void testFindUser() {
        users.addUser(user1);
        assertEquals(user1, users.findUser("bob", "bob123"));
        assertNull(users.findUser("bill", "bill456"));
    }

    // @Test
    // void testToJson() {
    //     users.addUser(user1);
    //     users.addUser(user2);
    //     JSONObject jsonObject = new JSONObject();
    //     jsonObject.put("users", list);

    //     assertEquals(jsonObject.getJSONArray("users"), users.toJson().getJSONArray("users"));   

    // }

}
