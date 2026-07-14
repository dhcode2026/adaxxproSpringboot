package com.adz.adzimpression.payload.smartbid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SmartBidData implements Serializable {

    private List<InformationSmartBid>  informationSmartBid;
}
