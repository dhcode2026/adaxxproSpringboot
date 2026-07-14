package com.adz.adzimpression.payload.kibanatotalbiddata;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaTotalBidDataData {

    private List<InformationKibanaTotalBidData> informationKibanaTotalBidData;
}
