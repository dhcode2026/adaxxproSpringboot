package com.adz.adzimpression.payload.dashboard;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public  class Metrics {

    private Double spend;
    private Long clicks;
    private Long conversion ;
    private Long impressions ;
    private Double ctr ;
}
