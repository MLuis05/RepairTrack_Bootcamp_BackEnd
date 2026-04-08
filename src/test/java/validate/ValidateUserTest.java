package validate;
import com.spring.vehicleRepair.enums.Role;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.User;
import com.spring.vehicleRepair.validate.ValidateUser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ValidateUserTest {
    @Test
    public void validateUserId() {
        User user = new User();
        user.setIdUser(1L);
        ValidateUser validateUser = new ValidateUser(user);
        assertEquals(1L, validateUser.validateIdUser(), "The user Id match");
    }

    @Test
    public void validateUserName() {
        User user = new User();
        user.setUserName("johndoe");
        ValidateUser validateUser = new ValidateUser(user);
        assertEquals("johndoe", validateUser.validateUserName(), "The user Name match");
    }

    @Test
    public void validateUserPassword() {
        User user = new User();
        user.setPass("password123");
        ValidateUser validateUser = new ValidateUser(user);
        assertEquals("password123", validateUser.validatePassword(), "The user Password match");
    }

    @Test
    public void validateUserRole() {
        User user = new User();
        user.setRole(Role.ADMIN);
        ValidateUser validateUser = new ValidateUser(user);
        assertEquals(Role.ADMIN, validateUser.validateRole(), "The user Role match");
    }

    @Test 
    public void validateName() {
        User user = new User();
        user.setName("John Doe");
        ValidateUser validateUser = new ValidateUser(user);
        assertEquals("John Doe", validateUser.validateName(), "The user Name match");
    }   
}
