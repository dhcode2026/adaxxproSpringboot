package com.adz.adzimpression.payload.conversionmmptype;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConversionMmpTypeData {

    private List<InformationConversionMmpType> informationConversionMmpTypes;
}
