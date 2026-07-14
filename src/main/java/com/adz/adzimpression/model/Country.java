package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "countries")
public class Country implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String iso3;
    private Integer numericCode;
    private String iso2;
    private Integer phonecode;
    private String capital;
    private String currency;
    private String currencyName;
    private String currencySymbol;
    private String tld;
    @Column(name = "native")
    private String natives;
    private String region;
    private Integer regionId;
    private String subregion;
    private Integer subregionId;
    private String nationality;
    @Column(length = 8192)
    private String timezones;
    @Column(length = 1024)
    private String translations;
    @Column(precision = 38, scale = 6)
    private BigDecimal latitude;
    @Column(precision = 38, scale = 6)
    private BigDecimal longitude;
    private String emoji;
    private String emojiu;
    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private String createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private String updatedAt;
    private Integer flag;
    private String wikidataid;


    @OneToMany(mappedBy = "country",cascade = CascadeType.ALL,fetch =  FetchType.EAGER)
    @JsonManagedReference
    private Set<PrimaryRegion> primaryRegion;
}
