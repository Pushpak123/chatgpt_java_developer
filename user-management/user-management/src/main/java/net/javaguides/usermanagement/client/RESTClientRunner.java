//package net.javaguides.usermanagement.client;
//
//import net.javaguides.usermanagement.dto.UserDto;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class RESTClientRunner implements CommandLineRunner {
//
//    private final RESTClient restClient;
//
//    public RESTClientRunner(RESTClient restClient) {
//        this.restClient = restClient;
//    }
//
//    @Override
//    public void run(String... args) {
//        // Create a new user
//        UserDto createdUser = restClient.createUser();
//        System.out.println("Created User: " + createdUser);
//
//        // Get user by ID
//        UserDto user = restClient.getUserById(createdUser.id());
//        System.out.println("Fetched User: " + user);
//
//        // Get all users
//        List<UserDto> allUsers = restClient.getAllUsers();
//        System.out.println("All Users: " + allUsers);
//
//        // Update user
//        UserDto updatedUser = restClient.updateUser(createdUser.id());
//        System.out.println("Updated User: " + updatedUser);
//
//        // Delete user
//        restClient.deleteUser(createdUser.id());
//        System.out.println("User deleted with ID: " + createdUser.id());
//    }
//}
