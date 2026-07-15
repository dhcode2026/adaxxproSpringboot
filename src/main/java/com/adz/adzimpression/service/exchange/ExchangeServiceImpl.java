package com.adz.adzimpression.service.exchange;

import com.adz.adzimpression.exception.ResourceAlreadyExistsException;
import com.adz.adzimpression.model.Exchange;
import com.adz.adzimpression.payload.exchange.ApiRequestExchange;
import com.adz.adzimpression.payload.exchange.ApiResponseExchange;
import com.adz.adzimpression.payload.exchange.ExchangeData;
import com.adz.adzimpression.payload.exchange.InformationExchange;
import com.adz.adzimpression.repository.ExchangeRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class ExchangeServiceImpl implements ExchangeService {


    private  ExchangeRepository exchangeRepository;
    private  ModelMapper mapper;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseExchange getAllExchange() {

        List<InformationExchange> informationExchanges=exchangeRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationExchanges,"Exchanges fetched successfully.");
    }

    @Override
    public ApiResponseExchange createExchange(ApiRequestExchange apiRequestExchange, HttpServletRequest header) {

        if (exchangeRepository.existsByName(apiRequestExchange.getName())) {
            throw new ResourceAlreadyExistsException(409, "Exchange name already exists");
        }

        if (exchangeRepository.existsByExchangeEKey(apiRequestExchange.getExchangeEKey())) {
            throw new ResourceAlreadyExistsException(409, "Exchange EKey already exists");
        }

        if (exchangeRepository.existsByExchangeIKey(apiRequestExchange.getExchangeIKey())) {
            throw new ResourceAlreadyExistsException(409, "Exchange IKey already exists");
        }
        Exchange exchange = mapper.map(apiRequestExchange, Exchange.class);
        exchange.setExchangeUniqueId(exchangeRepository.findNextExchangeUniqueId());
        Exchange savedExchange = exchangeRepository.save(exchange);
        auditLogService.auditlogsave("Exchange",savedExchange.getExchangeId(), Long.valueOf(header.getHeader("userId")),"created",apiRequestExchange);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedExchange)),"Exchange created successfully.");
    }

    @Override
    public long getExchangeId() {
        return exchangeRepository.findExchangeId();
    }

    @Override
    public long getExchangeUniqueId() {
        return exchangeRepository.findNextExchangeUniqueId();
    }

    private ApiResponseExchange buildResponse(int statusCode, List<InformationExchange> data, String message)
    {
        return new ApiResponseExchange(statusCode,new ExchangeData(data==null? Collections.emptyList():data),message);
    }

    private InformationExchange mapToInfo(Exchange exchange)
    {
        return mapper.map(exchange, InformationExchange.class);
    }
}
