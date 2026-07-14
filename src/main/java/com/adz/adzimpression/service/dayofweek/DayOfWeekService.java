package com.adz.adzimpression.service.dayofweek;

import com.adz.adzimpression.payload.dayofweek.DayOfWeekRequest;
import com.adz.adzimpression.payload.dayofweek.DayOfWeekResponse;

import java.util.List;

public interface DayOfWeekService {

    List<DayOfWeekResponse> dayOfWeek(DayOfWeekRequest request);

}
