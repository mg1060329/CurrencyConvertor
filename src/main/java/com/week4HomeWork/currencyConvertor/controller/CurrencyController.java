package com.week4HomeWork.currencyConvertor.controller;

import com.week4HomeWork.currencyConvertor.dto.CurrencyDTO;
import com.week4HomeWork.currencyConvertor.service.CurrencyService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class CurrencyController {

    private CurrencyService currencyService;

    @GetMapping("/convertCurrency")
    public ResponseEntity<CurrencyDTO> convertCurrency(
            @RequestParam String fromCurrency,
            @RequestParam String toCurrency,
            @RequestParam double units){
        CurrencyDTO currencyDTO = currencyService
                .convert(fromCurrency,toCurrency,units);
        return  ResponseEntity.ok(currencyDTO);
    }

}
