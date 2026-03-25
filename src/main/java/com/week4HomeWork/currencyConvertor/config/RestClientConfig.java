package com.week4HomeWork.currencyConvertor.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Value("${freecurrency.api.key}")
    private String apiKey;

    @Value("${freecurrency.base.url}")
    private String baseUrl;

    @Bean
    public RestClient restClient(){
        return RestClient
                .builder()
                .baseUrl(baseUrl + "?apikey=" + apiKey)
                .build();
    }

}
