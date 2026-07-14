package com.adz.adzimpression.payload.addrule;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestAddRule implements Serializable {

    private String SelectType;
    private String SelectOperator;
    private String enterValue;
}
