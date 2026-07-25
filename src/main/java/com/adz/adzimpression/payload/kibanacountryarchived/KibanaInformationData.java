package com.adz.adzimpression.payload.kibanacountryarchived;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaInformationData {
    private List<InformationKibanaCountryArchived> kibanaCountryList;
    private Integer page;
    private Integer size;
    private Long totalRows;
    private Long totalPages;
}
