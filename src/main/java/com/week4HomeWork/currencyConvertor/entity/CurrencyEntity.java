package com.week4HomeWork.currencyConvertor.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table
@Data
public class CurrencyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fromCurrency;

    @Column(nullable = false)
    private String toCurrency;

    @Column(nullable = false)
    private double units;

    @Column(nullable = false)
    private double rate;

    @Column(nullable = false)
    private double convertedAmount;

}
