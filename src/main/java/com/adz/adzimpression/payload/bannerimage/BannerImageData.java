package com.adz.adzimpression.payload.bannerimage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannerImageData implements Serializable {

    private List<InformationBannerImage> informationBannerImageList;
}
