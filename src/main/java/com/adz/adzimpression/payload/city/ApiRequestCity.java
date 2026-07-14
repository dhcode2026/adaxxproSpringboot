package com.adz.adzimpression.payload.city;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestCity {

    private String name;
    private boolean flag;
    private String type;
    private boolean excluded;
    private BigDecimal latitude;
    private BigDecimal longitude;

}
