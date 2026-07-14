package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CampaignInventory implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long campaignInventoryId;
    private String domainappname;
    private String domainappid;
    private String appstorename;
    private String cpmbidrange;
    private List<String> exchanges;

    @ManyToOne
    @JsonBackReference
    @JoinColumn(name = "campaign_id")
    private Campaign campaign;

}
