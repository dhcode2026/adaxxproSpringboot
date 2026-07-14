package com.adz.adzimpression.payload.brand.brandinfo;

import com.adz.adzimpression.model.KibanaFormula;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBrandInfo implements Serializable {

    private Long brandId;
    private String brandName;
    private String brandDomain;
    private String notes;
    private List<Integer> brandCategory;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
    private List<KibanaFormula> kibanaFormula;

}
