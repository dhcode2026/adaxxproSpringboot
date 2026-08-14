package com.adz.adzimpression.payload.onetimereport;

import lombok.Data;
import java.time.LocalDate;

@Data
public class DeviceTypeReportDto {
    private LocalDate date;
    private Long campaignId;
    private String campaignName;
    private Integer kibanaDeviceTypeId;
    private String deviceTypeName;
    private Double impressions;
    private Double requests;
    private Double responses;
    private Double wins;
}
