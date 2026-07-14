package com.adz.adzimpression.payload.brand;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestBrand {

    private String brandName;
    private String brandDomain;
    private String notes;
    private List<Integer> brandCategory;
}
