package com.adz.adzimpression.payload.dayofweek;


import lombok.Data;

import java.util.List;

@Data
public class DayOfWeekResponse {

    private List<DayOfWeekBasedResponse> dayOfWeekBased;
}
