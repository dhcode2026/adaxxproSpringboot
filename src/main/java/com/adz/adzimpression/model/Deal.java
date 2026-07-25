package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Deal implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dealId;
    private String exchange;
    private Integer exchangeId;
    private String dealTypeId;
    private String  commitmentType;
    private String dealName;
    private String description;
    private String additionalNotes;
    private String advertiserDomains;
    private String publisher;
    private LocalDate startDate;
    private LocalDate endDate;
    private String priceType;
    private Double price;
    private String impressions;
    private String mediaCost;
    private List<String> countries;
    private List<String> deviceTypes;
    private List<String> inventoryTypes;
    private List<String> formats;
    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "deal",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    private Set<Categories>  categories;
}
