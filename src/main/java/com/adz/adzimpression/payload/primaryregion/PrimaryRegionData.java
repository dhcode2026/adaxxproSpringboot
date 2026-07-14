package com.adz.adzimpression.payload.primaryregion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PrimaryRegionData implements Serializable {

    private List<InformationPrimaryRegion> informationPrimaryRegionList;
}
