//package com.example.demo.client;
//
//
//import com.example.demo.dto.UserDto;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//import java.util.Arrays;
//import java.util.List;
//
//@Service
//public class UserApiClient {
//
//    private final WebClient webClient;
//
//    public UserApiClient(WebClient webClient) {
//        this.webClient = webClient;
//    }
//
//    // Create
//    public UserDto createUser(UserDto userDto) {
//        return webClient.post()
//                .body(Mono.just(userDto), UserDto.class)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
//    }
//
//    // Get by ID
//    public UserDto getUserById(Long id) {
//        return webClient.get()
//                .uri("/{id}", id)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
//    }
//
//    // Get all
//    public List<UserDto> getAllUsers() {
//        return Arrays.asList(webClient.get()
//                .retrieve()
//                .bodyToMono(UserDto[].class)
//                .block());
//    }
//
//    // Update
//    public UserDto updateUser(Long id, UserDto userDto) {
//        return webClient.put()
//                .uri("/{id}", id)
//                .body(Mono.just(userDto), UserDto.class)
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
//    }
//
//    // Delete
//    public void deleteUser(Long id) {
//        webClient.delete()
//                .uri("/{id}", id)
//                .retrieve()
//                .toBodilessEntity()
//                .block();
//    }
//}
