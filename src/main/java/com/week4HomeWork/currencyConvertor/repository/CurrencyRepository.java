package com.week4HomeWork.currencyConvertor.repository;

import com.week4HomeWork.currencyConvertor.entity.CurrencyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CurrencyRepository extends JpaRepository<CurrencyEntity, Long> {

}
