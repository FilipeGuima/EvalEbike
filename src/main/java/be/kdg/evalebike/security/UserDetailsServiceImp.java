package be.kdg.evalebike.security;

import be.kdg.evalebike.domain.*;
import be.kdg.evalebike.repositories.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImp implements UserDetailsService {
    private final UserRepository userRepository;

    public UserDetailsServiceImp(final UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(final String username) throws UsernameNotFoundException {
        return userRepository.findByEmailIgnoreCase(username)
                .map(user -> {
                    if (!user.isAuthorized()) {
                        throw new UsernameNotFoundException("User is not authorized");
                    }

                    Role role;
                    switch (user) {
                        case Technician t -> role = Role.TECHNICIAN;
                        case Customer c -> role = Role.USER;
                        case WorkShopOwner w -> role = Role.WORKSHOP_OWNER;
                        case Admin a -> role = Role.ADMIN;
                        default -> throw new IllegalStateException("Unexpected value: " + user);
                    }

                    return new UserDetailsImpl(user.getEmail(), user.getPassword(), role, user.getUserId());
                })
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

}