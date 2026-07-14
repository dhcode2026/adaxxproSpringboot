package com.adz.adzimpression.payload.conversion;

import lombok.Data;

import java.util.List;

@Data
public class ApiRequestCreateSelectedMacros {
    private List<String> selectedMacros;
    private Long conversionId;
    private Long userId;
}
