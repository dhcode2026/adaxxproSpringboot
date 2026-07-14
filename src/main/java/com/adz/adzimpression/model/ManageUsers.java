package com.adz.adzimpression.model;

import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "manage_users")
public class ManageUsers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long manageUsersId;
    private String email;
    private String firstName;
    private String lastName;
    private String userAccess;
    private boolean administrative;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean addFunds;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private boolean assignAddFunds;
    private Integer status=1;

    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date updatedAt;
}
