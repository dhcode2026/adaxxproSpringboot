package com.adz.adzimpression.payload.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InventoryData implements Serializable {

    private List<InformationInventory> informationInventoryList;
}
