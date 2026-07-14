package com.adz.adzimpression.payload.dashboard;

import lombok.Data;

import java.util.Date;
import java.time.LocalDate;

@Data
public class ApiRequestDashboard {


    private Date startDate;
    private Date endDate;
    private Long userId;

}