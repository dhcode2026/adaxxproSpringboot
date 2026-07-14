package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "AuditingLog")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AuditingLog implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(columnDefinition = "text")
    private String eventStatus;
    private Long attributeId;
    @Column(columnDefinition = "text")
    private String attribute;
    private Long createdBy;
    @CreationTimestamp
    @Temporal(TemporalType.TIMESTAMP)
    private LocalDateTime createdAt;
    @Column(columnDefinition = "text")
    private  String event;

}
