package br.com.pantryfit.service;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import br.com.pantryfit.dto.UserRequest;
import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.ConflictException;
import br.com.pantryfit.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UserServiceTests {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, passwordEncoder);
    }

    @Test
    void registerPreservesCauseWhenDatabaseConstraintFails() {
        DataIntegrityViolationException cause =
                new DataIntegrityViolationException("duplicate key");
        when(userRepository.existsByUsername("gustavo")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("hashed");
        when(userRepository.saveAndFlush(any(User.class))).thenThrow(cause);

        ConflictException exception = assertThrows(
                ConflictException.class,
                () -> userService.register(
                        new UserRequest("gustavo", "secret123", "Gustavo")));

        assertSame(cause, exception.getCause());
    }
}
