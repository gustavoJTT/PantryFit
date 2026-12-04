package br.com.pantryfit.service;

import br.com.pantryfit.dto.UserRequest;
import br.com.pantryfit.dto.UserResponse;
import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.BadRequestException;
import br.com.pantryfit.exception.ConflictException;
import br.com.pantryfit.exception.ResourceNotFoundException;
import br.com.pantryfit.repository.UserRepository;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private static final String USERNAME_IN_USE = "Username is already in use";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(UserRequest request) {
        if (request.password().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadRequestException(
                    "Password must not exceed 72 bytes when encoded as UTF-8");
        }
        String username = request.username().toLowerCase(Locale.ROOT);
        if (userRepository.existsByUsername(username)) {
            throw new ConflictException(USERNAME_IN_USE);
        }

        User user = new User(
                username,
                passwordEncoder.encode(request.password()),
                request.displayName().trim());
        try {
            return toResponse(userRepository.saveAndFlush(user));
        } catch (DataIntegrityViolationException exception) {
            throw new ConflictException(USERNAME_IN_USE, exception);
        }
    }

    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String username) {
        User user = findByUsername(username);
        return toResponse(user);
    }

    @Transactional(readOnly = true)
    public User getRequiredUser(String username) {
        return findByUsername(username);
    }

    private User findByUsername(String username) {
        return userRepository.findByUsername(username.toLowerCase(Locale.ROOT))
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getDisplayName(),
                user.getCreatedAt());
    }
}
