package com.adz.adzimpression.security.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import java.util.Objects;
import java.util.Set;

@Component
public class SecurityRoleHelper  {



    public boolean hasRole(String role) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(role));
    }

    public boolean isSuperAdmin() {
        return hasRole("SuperAdmin");
    }

    public boolean isAgency() {
        return hasRole("Agency");
    }

    public boolean isAdvertiser() {
        return hasRole("Advertiser");
    }

    public boolean isAccountManager() {
        return hasRole("Accountmanager");
    }


    public boolean isSystemRole() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        Set<String> allowedRoles = Set.of(
                "SuperAdmin",
                "Agency",
                "Advertiser",
                "Accountmanager"
        );

        return auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(allowedRoles::contains);

    }



    public boolean validateAccess(Long ownerId, Long userId) {


        if(Objects.equals(ownerId, userId))
        {
            return true;
        }
       return false;
    }


    }
