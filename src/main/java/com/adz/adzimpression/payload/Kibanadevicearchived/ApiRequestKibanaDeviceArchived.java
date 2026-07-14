package com.adz.adzimpression.payload.Kibanadevicearchived;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestKibanaDeviceArchived {

    private List<String> domainType;
    private List<String> adType;
    private List<String> deviceType;
    private List<String> make;
    private List<String> model;
    private List<String> exchange;
    private List<String> country;
    private List<String> region;
    private List<String> format;
    private List<String> countryRegions;
    private Boolean filterType;



}
