package com.adz.adzimpression.payload.conversioncategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConversionCategoryData {

    private List<InformationConversionCategory> informationConversionCategoryList;

}
