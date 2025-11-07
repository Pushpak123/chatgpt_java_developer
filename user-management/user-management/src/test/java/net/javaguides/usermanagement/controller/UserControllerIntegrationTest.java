package net.javaguides.usermanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.javaguides.usermanagement.dto.UserDto;
import net.javaguides.usermanagement.entity.User;
import net.javaguides.usermanagement.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.config.location=classpath:application-integrationtest.properties")
@AutoConfigureMockMvc
public class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll(); // Clean database before each test
    }

    @Test
    void shouldCreateUser() throws Exception {
        // Given
        UserDto userDto = new UserDto(
                null,
                "Ravi",
                "Kumar",
                "ravi.kumar@example.com",
                LocalDate.of(1995, 8, 15)
        );

        // When & Then
        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(userDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.firstName", is("Ravi")))
                .andExpect(jsonPath("$.email", is("ravi.kumar@example.com")));
    }

    @Test
    void shouldGetUserById() throws Exception {
        // Given
        User user = new User();
        user.setFirstName("Ravi");
        user.setLastName("Kumar");
        user.setEmail("ravi.kumar@example.com");
        user.setDateOfBirth(LocalDate.of(1995, 8, 15));
        user = userRepository.save(user);

        // When & Then
        mockMvc.perform(get("/api/users/{id}", user.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(user.getId().intValue())))
                .andExpect(jsonPath("$.firstName", is("Ravi")))
                .andExpect(jsonPath("$.email", is("ravi.kumar@example.com")));
    }

    @Test
    void shouldReturnNotFoundWhenUserDoesNotExist() throws Exception {
        // When & Then
        mockMvc.perform(get("/api/users/{id}", 999)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldGetAllUsers() throws Exception {
        // Given
        User user1 = new User();
        user1.setFirstName("Ravi");
        user1.setLastName("Kumar");
        user1.setEmail("ravi.kumar@example.com");
        user1.setDateOfBirth(LocalDate.of(1995, 8, 15));

        User user2 = new User();
        user2.setFirstName("Priya");
        user2.setLastName("Sharma");
        user2.setEmail("priya.sharma@example.com");
        user2.setDateOfBirth(LocalDate.of(1992, 3, 10));

        userRepository.save(user1);
        userRepository.save(user2);

        // When & Then
        mockMvc.perform(get("/api/users")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()", is(2)))
                .andExpect(jsonPath("$[0].firstName", is("Ravi")))
                .andExpect(jsonPath("$[1].firstName", is("Priya")));
    }

    @Test
    void shouldUpdateUser() throws Exception {
        // Given
        User user = new User();
        user.setFirstName("Ravi");
        user.setLastName("Kumar");
        user.setEmail("ravi.kumar@example.com");
        user.setDateOfBirth(LocalDate.of(1995, 8, 15));
        user = userRepository.save(user);

        UserDto updatedUserDto = new UserDto(
                user.getId(),
                "UpdatedName",
                "Kumar",
                "updated.email@example.com",
                LocalDate.of(1995, 8, 15)
        );

        // When & Then
        mockMvc.perform(put("/api/users/{id}", user.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedUserDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("UpdatedName")))
                .andExpect(jsonPath("$.email", is("updated.email@example.com")));
    }

    @Test
    void shouldDeleteUser() throws Exception {
        // Given
        User user = new User();
        user.setFirstName("Ravi");
        user.setLastName("Kumar");
        user.setEmail("ravi.kumar@example.com");
        user.setDateOfBirth(LocalDate.of(1995, 8, 15));
        user = userRepository.save(user);

        // When & Then
        mockMvc.perform(delete("/api/users/{id}", user.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }
}
