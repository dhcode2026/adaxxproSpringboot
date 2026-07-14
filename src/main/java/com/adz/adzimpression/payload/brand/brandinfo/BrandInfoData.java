package com.adz.adzimpression.payload.brand.brandinfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BrandInfoData implements Serializable {

    private List<InformationBrandInfo> informationBrandInfos;
}
