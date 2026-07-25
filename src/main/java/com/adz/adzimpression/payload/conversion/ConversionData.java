package com.adz.adzimpression.payload.conversion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConversionData implements Serializable {

    private List<InformationConversion> informationConversion;

    public ConversionData(List<InformationConversion> informationConversion) {
        this.informationConversion = informationConversion;
    }

    private Integer page;

    private Integer size;

    private Long totalRows;

    private Long totalPages;
}
