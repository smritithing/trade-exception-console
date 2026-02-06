package com.nomura.tradeexception.controller;

import com.nomura.tradeexception.service.TradeExceptionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/exceptions")
public class TradeExceptionController {

    private final TradeExceptionService service;

public TradeExceptionController(TradeExceptionService service){
this.service=service;
}

@GetMapping("/health")
public String health(){
return"Exception Service is UP";
}
}