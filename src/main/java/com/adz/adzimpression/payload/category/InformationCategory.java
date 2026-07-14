package com.adz.adzimpression.payload.category;

import com.adz.adzimpression.model.CategoryValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCategory implements Serializable {

    private Long categoryId;
    private  String categoryCode;
    private String name;
    private List<CategoryValue> categoryValues;
}
