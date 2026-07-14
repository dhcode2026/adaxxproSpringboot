package com.adz.adzimpression.payload.exchange;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExchangeData implements Serializable {

    private List<InformationExchange> informationExchanges;
}
