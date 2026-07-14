package com.adz.adzimpression.payload.reporttype;
import com.adz.adzimpression.model.ReportDimensions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationReportType implements Serializable {
    private Long reporttypeId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
    private Set<ReportDimensions> reportDimensions;
    
}
