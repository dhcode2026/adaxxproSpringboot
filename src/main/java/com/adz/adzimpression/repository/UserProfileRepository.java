package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.User;
import com.adz.adzimpression.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    UserProfile findByUser(User user);
}
