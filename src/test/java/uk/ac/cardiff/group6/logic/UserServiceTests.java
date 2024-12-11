package uk.ac.cardiff.group6.logic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import uk.ac.cardiff.group6.models.form.UserForm;
import uk.ac.cardiff.group6.models.datamodel.UsersTableModel;
import uk.ac.cardiff.group6.repositories.UserRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTests {

    private UserService userService;
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    @Test
    void addUser_whenEmailAlreadyExists_shouldThrowException() {
        // Arrange
        UserForm userForm = new UserForm();
        userForm.setEmail("testing@cardiff.ac.uk");
        userForm.setNhsNumber(123456789L);

        when(userRepository.existsByEmail(userForm.getEmail())).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> userService.addUser(userForm));
        assertEquals("Email already exists.", exception.getMessage());

        verify(userRepository, times(1)).existsByEmail(userForm.getEmail());
        verify(userRepository, never()).existsByNhsNumber(anyLong());
        verify(userRepository, never()).save(any(UsersTableModel.class));
    }

    @Test
    void addUser_whenNhsNumberAlreadyExists_shouldThrowException() {
        // Arrange
        UserForm userForm = new UserForm();
        userForm.setEmail("newuser@cardiff.ac.uk");
        userForm.setNhsNumber(123456789L);

        when(userRepository.existsByEmail(userForm.getEmail())).thenReturn(false);
        when(userRepository.existsByNhsNumber(userForm.getNhsNumber())).thenReturn(true);

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> userService.addUser(userForm));
        assertEquals("NHS Number already exists.", exception.getMessage());

        verify(userRepository, times(1)).existsByEmail(userForm.getEmail());
        verify(userRepository, times(1)).existsByNhsNumber(userForm.getNhsNumber());
        verify(userRepository, never()).save(any(UsersTableModel.class));
    }

    @Test
    void addUser_whenDataIsValid_shouldSaveUser() {
        // Arrange
        UserForm userForm = new UserForm();
        userForm.setName("Jane Doe");
        userForm.setEmail("newuser@cardiff.ac.uk");
        userForm.setNhsNumber(987654321L);

        when(userRepository.existsByEmail(userForm.getEmail())).thenReturn(false);
        when(userRepository.existsByNhsNumber(userForm.getNhsNumber())).thenReturn(false);

        // Act
        assertDoesNotThrow(() -> userService.addUser(userForm));

        // Assert
        verify(userRepository, times(1)).existsByEmail(userForm.getEmail());
        verify(userRepository, times(1)).existsByNhsNumber(userForm.getNhsNumber());
        verify(userRepository, times(1)).save(Mockito.argThat(newUser ->
                newUser.getName().equals(userForm.getName()) &&
                        newUser.getEmail().equals(userForm.getEmail()) &&
                        Long.valueOf(newUser.getNhsNumber()).equals(userForm.getNhsNumber()) &&
                        !newUser.isStaff() &&
                        newUser.getPassword() == null &&
                        newUser.getSalt() == null
        ));
    }
}
