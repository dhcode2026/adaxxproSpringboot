package com.adz.adzimpression.payload.conversionevent;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConversionEventData {

    private List<InformationConversionEvent> conversionEvents;
}
