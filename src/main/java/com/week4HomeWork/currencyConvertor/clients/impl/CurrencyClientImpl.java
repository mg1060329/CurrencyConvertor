package com.week4HomeWork.currencyConvertor.clients.impl;

import com.week4HomeWork.currencyConvertor.advice.ApiResponse;
import com.week4HomeWork.currencyConvertor.clients.CurrencyClient;
import com.week4HomeWork.currencyConvertor.exceptions.ResourceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
@AllArgsConstructor
public class CurrencyClientImpl implements CurrencyClient {

    private RestClient restClient;

    @Override
    public double getExchangeRate(String fromCurrency, String toCurrency) {
        try{
            ApiResponse<Map<String, Double>> response = restClient.get()
                    .uri("?base_currency=" + fromCurrency)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError,(res,req)-> {
                        throw new ResourceNotFoundException("Invalid Currency code: " + fromCurrency);
                    })
                    .body(new ParameterizedTypeReference<>() {});
            Double rate = response.getData().get(toCurrency);
            return rate;
        } catch (Exception e) {
            throw new RuntimeException("Failed to get exchange rate", e);
        }
    }
}
