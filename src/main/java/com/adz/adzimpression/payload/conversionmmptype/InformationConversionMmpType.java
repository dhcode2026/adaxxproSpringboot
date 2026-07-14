package com.adz.adzimpression.payload.conversionmmptype;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationConversionMmpType {

    private Long conversionMmpTypeId;
    private String mmpName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
