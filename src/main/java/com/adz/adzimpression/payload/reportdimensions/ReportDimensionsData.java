package com.adz.adzimpression.payload.reportdimensions;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportDimensionsData implements Serializable {
    private List<InformationReportDimensions> informationReportDimensions;
    
}
