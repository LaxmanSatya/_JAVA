/*
14. Optional Class – UserService
Question: Search a user by ID and return Optional User or Optional.empty().

Code
*/
import java.util.*;

class User {
    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class UserService {

    ArrayList<User> list = new ArrayList<>();

    UserService() {
        list.add(new User(1, "Charan"));
        list.add(new User(2, "Satya"));
        list.add(new User(3, "Laxman"));
    }

    Optional<User> getUserById(int id) {

        for (User u : list) {
            if (u.id == id) {
                return Optional.of(u);
            }
        }

        return Optional.empty();
    }
}

public class OptionalUserServices {
    public static void main(String[] args) {

        UserService service = new UserService();

        Optional<User> result = service.getUserById(2);

        if (result.isPresent()) {
            System.out.println(result.get().name);
        } else {
            System.out.println("User not found");
        }
    }
}

/*
Output:-
=========

Ravi

Explanation
1. ArrayList stores User objects.
2. getUserById() searches for the ID.
3. Optional.of() returns the matching user.
4. Optional.empty() returns when user is not found.
5. isPresent() checks whether a value exists.
6. get() retrieves the value.
*/