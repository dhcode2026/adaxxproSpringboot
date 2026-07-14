package com.adz.adzimpression.payload.onetimereport;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdsSizeReportDto {

    @JsonProperty("date")
    private java.time.LocalDate date;

    @JsonProperty("campaignId")
    private Long campaignId;

    @JsonProperty("creativesId")
    private Long creativesId;

    @JsonProperty("name")
    private String name;

    @JsonProperty("creativeType")
    private String creativeType;

    @JsonProperty("bannerHeight")
    private Integer bannerHeight;

    @JsonProperty("bannerWidth")
    private Integer bannerWidth;

    @JsonProperty("vastVideoHeight")
    private Integer vastVideoHeight;

    @JsonProperty("vastVideoWidth")
    private Integer vastVideoWidth;

    @JsonProperty("kibanaTotalWin")
    private Double kibanaTotalWin;

    @JsonProperty("startCountSum")
    private Long startCountSum;

    @JsonProperty("percent25Sum")
    private Long percent25Sum;

    @JsonProperty("percent50Sum")
    private Long percent50Sum;

    @JsonProperty("percent75Sum")
    private Long percent75Sum;

    @JsonProperty("completeCountSum")
    private Long completeCountSum;

    @JsonProperty("mediaSpend")
    private Double mediaSpend;

    @JsonProperty("conversion")
    private Double conversion;

    @JsonProperty("formulaTotalWin")
    private Double formulaTotalWin;

    @JsonProperty("totalClicks")
    private Long totalClicks;

    @JsonProperty("impressionsWon")
    private Double impressionsWon;
}
