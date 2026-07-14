package com.adz.adzimpression.payload.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationInventory implements Serializable {

    private Long inventoryId;
    private String name;
    private String listType;
    private String domains;
    private byte[] fileData;
    private Date createdAt;
    private Date updatedAt;
}
