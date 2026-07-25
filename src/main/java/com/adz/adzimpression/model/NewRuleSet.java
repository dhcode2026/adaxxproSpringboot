package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NewRuleSet implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long newRuleSetId;
    private List<String> AddToAudiences;
    private  List<String> RemoveFromAudiences;
    private List<String> AddToConversions;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "universal_pixels_id")
    private UniversalPixels universalPixels;

    @OneToMany(mappedBy = "newRuleSet",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<AddRule> addRules;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
