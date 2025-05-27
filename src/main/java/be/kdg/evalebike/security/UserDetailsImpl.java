package be.kdg.evalebike.security;

import be.kdg.evalebike.domain.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class UserDetailsImpl extends User{
    private final long userId;
    private final Role role;
    
    public UserDetailsImpl(final String username, final String password, final Role role, long userId) {
        super(username, password, List.of(new SimpleGrantedAuthority("ROLE_" + role.name())));
        this.role = role;
        this.userId = userId;
    }

    public long getUserId() {
        return userId;
    }

    public Role getRole() {
        return role;
    }
}