package com.adz.adzimpression.payload.publishinventoryarchive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationPublishInventoryArchive implements Serializable {


    private String publisherId;
    private String domain;
    private Long yesterdayAuction;
    private Double observedCPM;
    private String exchange;
    private String adzType;
    private String publisherName;




}
