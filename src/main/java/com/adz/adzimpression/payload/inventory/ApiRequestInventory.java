package com.adz.adzimpression.payload.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestInventory {

    private String name;
    private String listType;
    private String domains;
}
