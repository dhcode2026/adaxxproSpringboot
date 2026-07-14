package com.adz.adzimpression.payload.addons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestAddons {

    private String name;
    private String serviceProvider;
    private double addOnAmount;
    private String addOnType;
}
