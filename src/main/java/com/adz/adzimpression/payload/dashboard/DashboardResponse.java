package com.adz.adzimpression.payload.dashboard;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class DashboardResponse {
    private List<ExchangeNameBasedResponse> exchangeNameBased ;
}