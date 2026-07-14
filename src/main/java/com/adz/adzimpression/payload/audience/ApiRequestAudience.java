package com.adz.adzimpression.payload.audience;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestAudience {

    private String name;
    private String notes;
}
