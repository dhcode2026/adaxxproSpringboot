package com.adz.adzimpression.payload.bannersize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannerSizeData {

    private List<InformationBannerSize> informationBannerSizes;
}
