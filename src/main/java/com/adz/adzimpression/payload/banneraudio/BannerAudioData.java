package com.adz.adzimpression.payload.banneraudio;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannerAudioData implements Serializable {

    private List<InformationBannerAudio>  informationBannerAudio;
}
