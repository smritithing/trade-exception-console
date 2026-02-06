package com.nomura.tradeexception.repository;

import com.nomura.tradeexception.domain.TradeException;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeExceptionRepository extends JpaRepository<TradeException, Long> {
}
