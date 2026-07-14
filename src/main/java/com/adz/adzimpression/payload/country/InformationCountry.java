package com.adz.adzimpression.payload.country;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCountry implements Serializable {

    private Long id;
    private String name;
    private String iso3;
    private String iso2;
    private BigDecimal latitude;
    private BigDecimal longitude;
}
