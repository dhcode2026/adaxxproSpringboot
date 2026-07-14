package com.adz.adzimpression.payload.deal;

import com.adz.adzimpression.model.Categories;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationDeal implements Serializable {

    private Long dealId;
    private String exchange;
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
    private Set<Categories> categories;
    private String dealTypeId;
    private Integer exchangeId;
}
