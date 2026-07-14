package com.adz.adzimpression.payload.banners;

import com.adz.adzimpression.model.BannerAudio;
import com.adz.adzimpression.model.BannerImage;
import com.adz.adzimpression.model.BannerNative;
import com.adz.adzimpression.model.BannerVideos;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBanners implements Serializable {

    private List<BannerImage> bannerImage;
    private List<BannerNative> bannerNative;
    private List<BannerAudio> bannerAudio;
    private List<BannerVideos>  bannerVideos;
}
