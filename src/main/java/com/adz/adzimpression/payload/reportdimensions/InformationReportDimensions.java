package com.adz.adzimpression.payload.reportdimensions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationReportDimensions implements Serializable {
    private Long reportdimensionsId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
    
}
