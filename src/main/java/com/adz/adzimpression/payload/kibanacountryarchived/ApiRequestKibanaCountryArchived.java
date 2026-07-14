package com.adz.adzimpression.payload.kibanacountryarchived;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestKibanaCountryArchived {

    private List<String> adType;
    private List<String> deviceType;
    private List<String> exchange;
    private List<String> country;
    private List<String> region;
    private List<String> adSize;
    private Boolean filterType;
    private List<String> format;

}
