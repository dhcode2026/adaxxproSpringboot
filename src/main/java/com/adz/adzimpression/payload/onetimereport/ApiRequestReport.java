package com.adz.adzimpression.payload.onetimereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiRequestReport {

    private String name;

    private Integer reportTypeId;

    private Integer dimensionsId;

    private String startDate;

    private String endDate;

    private Boolean conversionPixels;

    private String interval;

    private String scopeType;

    private List<Integer> scopes;

    public Integer getDimensionId() {
        return this.dimensionsId;
    }

}

