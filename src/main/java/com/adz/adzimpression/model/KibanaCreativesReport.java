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
public class KibanaCreativesReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kibanaCreativesReportId;
    private String exchangeName;
    private Long creativeId;
    private Integer totalWin;
    private Integer totalRequest;
    private Integer totalResponse;
    private Integer clicks;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
