package com.atbank.gateway_app.controller;

import com.atbank.gateway_app.model.service.AbstractProductService;
import com.atbank.gateway_app.model.service.AbstractTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("gateway/transaction")
@RestController
public class TransactionController
{
    // Buradan -> AbstractProductService tanimlandi.
    @Autowired
    private AbstractTransactionService transactionService;
}
