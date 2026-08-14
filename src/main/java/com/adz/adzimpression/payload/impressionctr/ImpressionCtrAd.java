package com.adz.adzimpression.payload.impressionctr;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ImpressionCtrAd {
    private Long creativeId;
    private String adsName;
    private Long totalWin;
    private Long clicks;
    private Double totalCtr;
}
