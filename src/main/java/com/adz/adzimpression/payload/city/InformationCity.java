package com.adz.adzimpression.payload.city;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCity implements Serializable {

    private Long cityId;
    private String name;
    private boolean excluded;
    private boolean flag;
    private BigDecimal latitude;
    private BigDecimal longitude;

}
