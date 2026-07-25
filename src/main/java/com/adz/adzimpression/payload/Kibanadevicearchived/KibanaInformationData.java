package com.adz.adzimpression.payload.Kibanadevicearchived;

import com.adz.adzimpression.payload.kibanacountryarchived.InformationKibanaCountryArchived;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaInformationData {
    private List<InformationKibanaDeviceArchived> kibanaInformationData;
    private Integer page;
    private Integer size;
    private Long totalRows;
    private Long totalPages;

}
