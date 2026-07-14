package com.adz.adzimpression.payload.kibanaexchangereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestKibanaExchangeReport {
    private String name;
    private Date startDate;
    private Date endDate;
}
