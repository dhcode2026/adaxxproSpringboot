package com.adz.adzimpression.payload.impressionctr;
import lombok.Data;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Data
public class ImpCtrRequestDashboard {
    private Date startDate;
    private Date endDate;
    private List<String> cities;
}
