package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pacing implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pacingId;

    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;
    private Boolean updatestatus;
    private String pacingstatus;
    private String pacingtype;
    private String pacingMode;
    private String flightDate;
    private String flightStartDate;
    private String flightEndDate;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
