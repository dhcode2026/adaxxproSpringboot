package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BillingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long BillingHistoryId;
    private Long userId;
    private double fundAdd;
    private double fundSub;
    private double availableFund;
    private double totalFund;
    private Long campaignId;
    private String userName;
    private String campaignName;
    private Status status=Status.PENDING;
    private String statusUpdatedBy;
    private UUID uuid;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime approvedAt;
}
