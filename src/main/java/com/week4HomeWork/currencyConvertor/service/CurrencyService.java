package com.week4HomeWork.currencyConvertor.service;

import com.week4HomeWork.currencyConvertor.clients.CurrencyClient;
import com.week4HomeWork.currencyConvertor.dto.CurrencyDTO;
import com.week4HomeWork.currencyConvertor.entity.CurrencyEntity;
import com.week4HomeWork.currencyConvertor.repository.CurrencyRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CurrencyService {

    private CurrencyClient currencyClient;
    private CurrencyRepository currencyRepository;
    private ModelMapper modelMapper;


    public CurrencyDTO convert(String fromCurrency, String toCurrency, double units) {

        double rate = currencyClient.getExchangeRate(fromCurrency,toCurrency);
        double converted = units * rate;

        CurrencyDTO currencyDTO = new CurrencyDTO(fromCurrency,toCurrency,units,rate,converted);
        CurrencyEntity savedCurrencyEntity  = currencyRepository.save(
                modelMapper.map(currencyDTO,CurrencyEntity.class));
        return modelMapper.map(savedCurrencyEntity,CurrencyDTO.class);

        // Persist conversion history (entity + repository)
//        CurrencyEntity currencyEntity = new CurrencyEntity();
//        currencyEntity.setFromCurrency(fromCurrency);
//        currencyEntity.setToCurrency(toCurrency);
//        currencyEntity.setUnits(units);
//        currencyEntity.setRate(rate);
//        currencyEntity.setConvertedAmount(converted);
//        currencyRepository.save(currencyEntity);
//        return new CurrencyDTO(fromCurrency,toCurrency,units,rate,converted);

    }
}
