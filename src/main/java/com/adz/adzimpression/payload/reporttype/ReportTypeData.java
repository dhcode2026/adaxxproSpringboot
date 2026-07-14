package com.adz.adzimpression.payload.reporttype;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReportTypeData implements Serializable {

    private List<InformationReportType> informationReportType;
    
}
