package com.adz.adzimpression.payload.onetimereport;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CountryReportDto {

    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("campaignId")
    private Long campaignId;

    @JsonProperty("campaignName")
    private String campaignName;

    @JsonProperty("country")
    private String country;

    @JsonProperty("request")
    private Double request;

    @JsonProperty("response")
    private Double response;

    @JsonProperty("totalWin")
    private Double totalWin;

    @JsonProperty("clicks")
    private Double clicks;
}
