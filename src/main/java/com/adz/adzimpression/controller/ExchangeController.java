package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.exchange.ApiRequestExchange;
import com.adz.adzimpression.payload.exchange.ApiResponseExchange;
import com.adz.adzimpression.service.exchange.ExchangeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/exchange")
@AllArgsConstructor
public class ExchangeController {

    private ExchangeService exchangeService;


    @GetMapping("/getAllExchange")
    public ResponseEntity<ApiResponseExchange> getAllExchange()
    {
        return ResponseEntity.ok(exchangeService.getAllExchange());
    }

    @GetMapping("/getExchangeId")
    public ResponseEntity<Long> getExchangeId()
    {
        return ResponseEntity.ok(exchangeService.getExchangeId());
    }

    @GetMapping("/getExchangeUniqueId")
    public ResponseEntity<Long> getExchangeUniqueId()
    {
        return ResponseEntity.ok(exchangeService.getExchangeUniqueId());
    }

    @PostMapping("/createExchange")
    public ResponseEntity<ApiResponseExchange> createExchange(@RequestBody ApiRequestExchange apiRequestExchange, HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(exchangeService.createExchange(apiRequestExchange,header));
    }
}



