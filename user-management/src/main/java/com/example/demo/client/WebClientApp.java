//package com.example.demo.client;
//
//
//import com.example.demo.dto.UserDto;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//import java.time.LocalDate;
//
//@SpringBootApplication
//public class WebClientApp implements CommandLineRunner {
//
//    private final UserApiClient userApiClient;
//
//    public WebClientApp(UserApiClient userApiClient) {
//        this.userApiClient = userApiClient;
//    }
//
//    public static void main(String[] args) {
//        SpringApplication.run(WebClientApp.class, args);
//    }
//
//    @Override
//    public void run(String... args) {
//        // 1. Create
//        UserDto newUser = new UserDto();
//        newUser.setFirstName("Alice");
//        newUser.setLastName("Brown");
//        newUser.setEmail("alice.brown@example.com");
//        newUser.setDateOfBirth(LocalDate.of(1995, 3, 21));
//
//        UserDto created = userApiClient.createUser(newUser);
//        System.out.println("✅ Created User: " + created);
//
//        // 2. Get by ID
//        UserDto fetched = userApiClient.getUserById(created.getId());
//        System.out.println("🔍 Fetched User: " + fetched);
//
//        // 3. Update
//        fetched.setLastName("Williams");
//        UserDto updated = userApiClient.updateUser(fetched.getId(), fetched);
//        System.out.println("✏️ Updated User: " + updated);
//
//        // 4. Get All
//        System.out.println("📋 All Users: " + userApiClient.getAllUsers());
//
//        // 5. Delete
//        userApiClient.deleteUser(updated.getId());
//        System.out.println("🗑️ Deleted user with ID: " + updated.getId());
//    }
//}
