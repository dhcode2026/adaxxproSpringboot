package com.adz.adzimpression.payload.impressionctr;

import lombok.Data;
import java.util.List;

@Data
public class ImpressionCtrResponse {
    private List<ImpressionCtrCountry> impressionCtrCountries;
}