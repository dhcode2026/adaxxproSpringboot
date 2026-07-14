package com.adz.adzimpression.security.service;

import com.adz.adzimpression.model.Role;
import com.adz.adzimpression.model.User;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.Collection;
import java.util.List;

@Data
public class CustomUserDetails implements UserDetails {


    private Long userId;
    private String password;
    private String email;
    private Role role;
    private Long roleId;
    private Long agencyId;
    private Long advertiserId;


    public CustomUserDetails(Long userId, String password, String email, Role role, Long roleId, Long agencyId, Long advertiserId) {
        this.userId = userId;
        this.password = password;
        this.email = email;
        this.role = role;
        this.roleId = roleId;
        this.agencyId = agencyId;
        this.advertiserId = advertiserId;
    }

    public static CustomUserDetails build(User user)
    {
        return new CustomUserDetails(
                user.getUserId(),
                user.getPassword(),
                user.getEmail(),
                user.getRole(),
                user.getRoleId(),
                user.getAgencyId(),
                user.getAdvertiserId()
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return   List.of(
                new SimpleGrantedAuthority(role.getRoleName())
        );
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
