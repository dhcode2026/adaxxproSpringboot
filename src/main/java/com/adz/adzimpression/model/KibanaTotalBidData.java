package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class KibanaTotalBidData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kibanaTotalBidDataId;
    private String exchangeName;
    private Long bidTotalRequest;
    private Long bidTotalResponse;
    private Double bidTotalWinPercentage;
    @CreationTimestamp
    @Column(updatable = false)
    private Date createdAt;
    @UpdateTimestamp
    private Date updatedAt;
}
