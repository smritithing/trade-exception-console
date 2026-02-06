package com.nomura.tradeexception.service;

import com.nomura.tradeexception.repository.TradeExceptionRepository;
import org.springframework.stereotype.Service;

@Service
public class TradeExceptionService {
    private final TradeExceptionRepository repository;

    public TradeExceptionService(TradeExceptionRepository repository){
        this.repository = repository;
    }
}
