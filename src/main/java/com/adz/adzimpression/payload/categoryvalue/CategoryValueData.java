package com.adz.adzimpression.payload.categoryvalue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryValueData implements Serializable {

    private List<InformationCategoryValue> informationCategoryValues;
}
