package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OneTimeReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Integer reportTypeId;
    private Integer dimensionsId;
    private String reportName;
    private Boolean conversionPixels;
    private String groupBy;
    private String interval;
    private String scopeType;
    private String scopes;
    private String csvFilePath;
    private String requestPayload;
    private LocalDateTime createdTime;
    private LocalDateTime expireTime;
    private String status;
    @CreationTimestamp
    private LocalDateTime createdAt;
}

