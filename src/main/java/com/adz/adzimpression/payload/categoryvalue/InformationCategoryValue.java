package com.adz.adzimpression.payload.categoryvalue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCategoryValue implements Serializable {

    private Long categoryValueId;
    private String name;
    private String value;
}
