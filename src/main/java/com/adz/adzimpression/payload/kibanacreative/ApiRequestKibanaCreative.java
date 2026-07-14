package com.adz.adzimpression.payload.kibanacreative;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.sql.Date;


@Data
@AllArgsConstructor
public class ApiRequestKibanaCreative {

    private Long campaignId;
    private Long creativeId;
    private Date startDate;
    private Date endDate;

}
