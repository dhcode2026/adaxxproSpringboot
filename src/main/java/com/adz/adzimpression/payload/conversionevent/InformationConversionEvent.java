package com.adz.adzimpression.payload.conversionevent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationConversionEvent {

    private Long conversionEventId;
    private String eventName;
    private String mapName;
    private Double eventValue;
}
