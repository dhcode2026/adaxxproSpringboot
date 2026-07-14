package com.adz.adzimpression.model;

import java.util.Date;

import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Getter
@Setter
@Table(name = "add_ons")
@NoArgsConstructor
@AllArgsConstructor
public class Addons {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addonsId;
    private String name;
    private String serviceProvider;
    private double addOnAmount;
    private String addOnType;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    @Column(updatable = false)
    private Date createdAt;
    @UpdateTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;

}