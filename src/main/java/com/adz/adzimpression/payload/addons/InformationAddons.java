package com.adz.adzimpression.payload.addons;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationAddons implements Serializable {

    private Long addonsId;
    private String name;
    private String serviceProvider;
    private double addOnAmount;
    private String addOnType;
    private Date createdAt;
    private Date updatedAt;
}
