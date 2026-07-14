package com.adz.adzimpression.payload.deal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DealData implements Serializable {

    private List<InformationDeal> informationDeal;
}
