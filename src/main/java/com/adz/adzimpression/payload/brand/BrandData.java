package com.adz.adzimpression.payload.brand;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrandData implements Serializable {

    private List<InformationBrand> informationBrands;
}
