package com.adz.adzimpression.payload.banners;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BannersData  implements Serializable {

    private List<InformationBanners> informationBanners;
}
