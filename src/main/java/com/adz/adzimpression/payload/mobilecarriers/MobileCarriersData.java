package com.adz.adzimpression.payload.mobilecarriers;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MobileCarriersData implements Serializable {

    private List<InformationMobileCarriers> informationMobileCarriers;
    
}
