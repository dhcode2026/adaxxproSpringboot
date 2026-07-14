package com.adz.adzimpression.payload.brand;

import com.adz.adzimpression.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBrand implements Serializable {


    private Long brandId;
    private String brandName;
    private String brandDomain;
    private String notes;
    private List<Integer> brandCategory;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
    private Set<Groups> groups;
    private Set<Audience> audiences;
    private Set<CRMAudience>  crmAudience;
    private Set<Conversion> conversions;
    private Set<UniversalPixels> universalPixels;
    private Set<Creatives> creatives;



}
