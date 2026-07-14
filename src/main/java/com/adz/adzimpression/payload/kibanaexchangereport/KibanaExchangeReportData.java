package com.adz.adzimpression.payload.kibanaexchangereport;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaExchangeReportData {

    private List<InformationKibanaExchangeReport> informationKibanaExchangeReports;
}
