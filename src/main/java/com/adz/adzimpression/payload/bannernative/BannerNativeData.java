package com.adz.adzimpression.payload.bannernative;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannerNativeData implements Serializable {

    private List<InformationBannerNative> informationBannerNative;
}
