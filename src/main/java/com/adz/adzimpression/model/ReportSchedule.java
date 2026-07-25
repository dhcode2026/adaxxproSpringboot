package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String name;

    private Integer reportType;

    private Integer dimension;

    private String interval;

    private String duration;

    private String repeatType;

    private LocalDate startDate;

    private String startTime;

    private LocalDate endDate;

    private String status;

    private String emails;

    private Long advertiserId;

    private Long accountId;

    @CreationTimestamp
    private LocalDateTime createdAt;
}

