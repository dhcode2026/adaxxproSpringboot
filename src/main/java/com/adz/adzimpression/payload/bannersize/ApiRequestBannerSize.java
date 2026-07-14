package com.adz.adzimpression.payload.bannersize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestBannerSize {

    private Integer width;
    private Integer height;
}
