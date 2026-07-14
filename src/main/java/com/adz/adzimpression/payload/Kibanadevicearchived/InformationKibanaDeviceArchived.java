package com.adz.adzimpression.payload.Kibanadevicearchived;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaDeviceArchived {
    private String deviceType;
    private String deviceMake;
    private String observedCPM;
    private String deviceModel;
    private String deviceOs;
    private String deviceOsVersion;
    private String adzType;
    private String exchange;
    private Long yesterdayAuction;

}
