package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class KibanaExchangeReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kibanaExchangeReportId;
    private Integer totalRequest;
    private Integer totalResponse;
    private String name;
    private double totalFillRate;
    private Integer impression;
    private Integer revenue;
    private Double mediaEcpm;
    private Integer clicks;
    private Double cmpBid;
    private Double platformMargin;
    private Double mediaSpend;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @Column(name="hour")
    private String hour;
}
