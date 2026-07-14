package com.adz.adzimpression.payload.category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestCategory {

    private  String categoryCode;
    private String name;

}
