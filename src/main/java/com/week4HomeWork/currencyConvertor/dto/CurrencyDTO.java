package com.week4HomeWork.currencyConvertor.dto;


import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CurrencyDTO {

    private String fromCurrency;
    private String toCurrency;
    private double units;
    private double rate;
    private double convertedAmount;

}
