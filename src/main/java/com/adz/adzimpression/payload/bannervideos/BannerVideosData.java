package com.adz.adzimpression.payload.bannervideos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannerVideosData implements Serializable {

    private List<InformationBannerVideos> informationBannerVideosList;
}
