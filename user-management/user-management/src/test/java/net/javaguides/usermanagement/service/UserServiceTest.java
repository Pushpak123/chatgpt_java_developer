package net.javaguides.usermanagement.service;

import net.javaguides.usermanagement.dto.UserDto;
import net.javaguides.usermanagement.entity.User;
import net.javaguides.usermanagement.exception.ResourceNotFoundException;
import net.javaguides.usermanagement.mapper.UserMapper;
import net.javaguides.usermanagement.repository.UserRepository;
import net.javaguides.usermanagement.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;


class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private UserDto userDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Initialize test data
        user = new User();
        user.setId(1L);
        user.setFirstName("Ravi");
        user.setLastName("Kumar");
        user.setEmail("ravi.kumar@example.com");
        user.setDateOfBirth(LocalDate.of(1995, 8, 15));

        userDto = new UserDto(
                1L,
                "Ravi",
                "Kumar",
                "ravi.kumar@example.com",
                LocalDate.of(1995, 8, 15)
        );
    }

    @Test
    void shouldCreateUser() {
        // Arrange
        when(userMapper.toEntity(userDto)).thenReturn(user);
        when(userRepository.save(user)).thenReturn(user);
        when(userMapper.toDto(user)).thenReturn(userDto);

        // Act
        UserDto createdUser = userService.createUser(userDto);

        // Assert
        assertThat(createdUser).isNotNull();
        assertThat(createdUser.id()).isEqualTo(1L);
        assertThat(createdUser.email()).isEqualTo("ravi.kumar@example.com");

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void shouldGetUserById() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userMapper.toDto(user)).thenReturn(userDto);

        // Act
        UserDto retrievedUser = userService.getUserById(1L);

        // Assert
        assertThat(retrievedUser).isNotNull();
        assertThat(retrievedUser.id()).isEqualTo(1L);

        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThatThrownBy(() -> userService.getUserById(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("User not found with id: 1");

        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void shouldGetAllUsers() {
        // Arrange
        User user2 = new User();
        user2.setId(2L);
        user2.setFirstName("Priya");
        user2.setLastName("Sharma");
        user2.setEmail("priya.sharma@example.com");
        user2.setDateOfBirth(LocalDate.of(1990, 5, 20));

        when(userRepository.findAll()).thenReturn(Arrays.asList(user, user2));
        when(userMapper.toDto(user)).thenReturn(userDto);
        when(userMapper.toDto(user2)).thenReturn(new UserDto(
                2L,
                "Priya",
                "Sharma",
                "priya.sharma@example.com",
                LocalDate.of(1990, 5, 20)
        ));

        // Act
        List<UserDto> users = userService.getAllUsers();

        // Assert
        assertThat(users).hasSize(2);
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void shouldUpdateUser() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(user)).thenReturn(user);
        UserDto updatedUserDto = new UserDto(
                1L,
                "UpdatedName",
                "Kumar",
                "updated.email@example.com",
                LocalDate.of(1995, 8, 15)
        );

        when(userMapper.toDto(user)).thenReturn(updatedUserDto);

        // Act
        UserDto updatedUser = userService.updateUser(1L, updatedUserDto);

        // Assert
        assertThat(updatedUser).isNotNull();
        assertThat(updatedUser.firstName()).isEqualTo("UpdatedName");

        verify(userRepository, times(1)).save(user);
    }

    @Test
    void shouldDeleteUser() {
        // Arrange
        when(userRepository.existsById(1L)).thenReturn(true);

        // Act
        userService.deleteUser(1L);

        // Assert
        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingUser() {
        // Arrange
        when(userRepository.existsById(1L)).thenReturn(false);

        // Act & Assert
        assertThatThrownBy(() -> userService.deleteUser(1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("User not found with id: 1");

        verify(userRepository, times(1)).existsById(1L);
    }
}

