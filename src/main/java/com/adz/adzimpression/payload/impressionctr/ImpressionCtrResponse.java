package com.adz.adzimpression.payload.impressionctr;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class ImpressionCtrResponse {
    private List<ImpressionCtrExchange> exchangeData;
}
