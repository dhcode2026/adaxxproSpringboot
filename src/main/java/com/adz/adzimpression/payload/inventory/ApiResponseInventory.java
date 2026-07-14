package com.adz.adzimpression.payload.inventory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseInventory implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private InventoryData inventoryData;
    @JsonProperty("message")
    private String message;
}
