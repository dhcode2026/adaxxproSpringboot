package com.adz.adzimpression.payload.primaryregion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestPrimaryRegion {

    private String name;
    private String countryCode;
    private Integer flipsCode;
    private String iso2;
    private String type;
    private String level;
    private String parentId;
    private Float latitude;
    private Float longitude;
    private Integer flag;
    private String wikidataid;
    private String iso3166_2;
}
