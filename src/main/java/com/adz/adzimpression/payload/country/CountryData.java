package com.adz.adzimpression.payload.country;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CountryData implements Serializable {

    private List<InformationCountry> informationCountries;
}
