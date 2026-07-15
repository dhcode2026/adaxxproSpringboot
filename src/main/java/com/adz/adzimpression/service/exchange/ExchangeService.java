package com.adz.adzimpression.service.exchange;

import com.adz.adzimpression.payload.exchange.ApiRequestExchange;
import com.adz.adzimpression.payload.exchange.ApiResponseExchange;
import jakarta.servlet.http.HttpServletRequest;

public interface ExchangeService {
    ApiResponseExchange getAllExchange();

    long getExchangeId();
    long getExchangeUniqueId();
    ApiResponseExchange createExchange(ApiRequestExchange apiRequestExchange, HttpServletRequest header);
}
