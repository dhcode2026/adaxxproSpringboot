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
@Table(name = "campaign_os_versions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CampaignOsVersions implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;
    private String ostype;
    private String minVersion;
    private String maxVersion;
    @CreationTimestamp
    private LocalDateTime createdAt;

}
