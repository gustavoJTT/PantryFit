package br.com.pantryfit.security;

import br.com.pantryfit.entity.User;
import br.com.pantryfit.exception.ResourceNotFoundException;
import br.com.pantryfit.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PantryFitUserDetailsService implements UserDetailsService {

    private final UserService userService;

    public PantryFitUserDetailsService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        try {
            User user = userService.getRequiredUser(username);
            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getUsername())
                    .password(user.getPasswordHash())
                    .authorities("ROLE_USER")
                    .build();
        } catch (ResourceNotFoundException exception) {
            throw new UsernameNotFoundException("User not found", exception);
        }
    }
}
