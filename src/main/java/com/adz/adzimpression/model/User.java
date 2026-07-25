package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "admin")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String email;
    private String password;
    private Long roleId;
    @CreationTimestamp
    @Column(updatable = false)
    private Instant createdAt;
    @UpdateTimestamp
    private Instant  updatedAt;
    @ManyToOne
    @JoinColumn(name = "role")
    private Role role;
    private Long agencyId;
    private Long advertiserId;
    private String firstName;
    private String lastName;
    private Long account_manager_id;


    @OneToOne(mappedBy = "user")
    private UserProfile userProfile;
}
