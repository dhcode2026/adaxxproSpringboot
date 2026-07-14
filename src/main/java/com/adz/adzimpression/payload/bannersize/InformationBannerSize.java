package com.adz.adzimpression.payload.bannersize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBannerSize {

    private Long id;
    private Integer width;
    private Integer height;
}
