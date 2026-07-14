package com.adz.adzimpression.payload.kibanatotalbiddata;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationKibanaTotalBidData {

    private Long kibanaTotalBidDataId;
    private String exchangeName;
    private Long bidTotalRequest;
    private Long bidTotalResponse;
    private Double bidTotalWinPercentage;
}
