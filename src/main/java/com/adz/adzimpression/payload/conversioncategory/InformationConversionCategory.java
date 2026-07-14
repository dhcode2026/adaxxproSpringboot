package com.adz.adzimpression.payload.conversioncategory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationConversionCategory {
    private Long conversionCategoryId;
    private String name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
