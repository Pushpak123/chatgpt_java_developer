//package net.javaguides.usermanagement.client;
//
//import net.javaguides.usermanagement.dto.UserDto;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//
//import java.time.LocalDate;
//import java.util.List;
//
//@Component
//public class RESTClient {
//
//    @Autowired
//    private WebClient webClient;
//
//    // Create a new user
//    public UserDto createUser() {
//        UserDto newUser = new UserDto(
//                null,
//                "Ravi",
//                "Kumar",
//                "ravi.kumar@example.com",
//                LocalDate.of(1995, 8, 15)
//        );
//
//        return webClient.post()
//                .body(Mono.just(newUser), UserDto.class)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block(); // Blocking for simplicity (not recommended in production)
//    }
//
//    // Get user by ID
//    public UserDto getUserById(Long id) {
//        return webClient.get()
//                .uri("/{id}", id)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
//    }
//
//    // Get all users
//    public List<UserDto> getAllUsers() {
//        return webClient.get()
//                .retrieve()
//                .bodyToFlux(UserDto.class)
//                .collectList()
//                .block();
//    }
//
//    // Update a user by ID
//    public UserDto updateUser(Long id) {
//        UserDto updatedUser = new UserDto(
//                id,
//                "Ravi",
//                "Kumar",
//                "ravi.updated@example.com",
//                LocalDate.of(1995, 8, 15)
//        );
//
//        return webClient.put()
//                .uri("/{id}", id)
//                .body(Mono.just(updatedUser), UserDto.class)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
//    }
//
//    // Delete a user by ID
//    public void deleteUser(Long id) {
//        webClient.delete()
//                .uri("/{id}", id)
//                .retrieve()
//                .toBodilessEntity()
//                .block();
//    }
//}
