package com.adz.adzimpression.payload.billinghistory;

import com.adz.adzimpression.model.Status;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBillingHistory {


    private Long BillingHistoryId;
    private Long userId;
    private double fundAdd;
    private double fundSub;
    private double availableFund;
    private double totalFund;
    private Long campaignId;
    private String userName;
    private String campaignName;
    private Status status;
    private String statusUpdatedBy;
    private UUID uuid;
    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
}
