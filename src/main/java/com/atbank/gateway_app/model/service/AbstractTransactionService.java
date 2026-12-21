package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.channel.model.ProductCallable;
import com.atbank.gateway_app.channel.model.TransactionCallable;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class AbstractTransactionService implements EntityService<JsonElement, Integer>
{
    @Autowired
    protected TransactionCallable transactionCallable;
}
