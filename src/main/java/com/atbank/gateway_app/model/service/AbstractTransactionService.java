package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.channel.model.TransactionCallable;
import com.atbank.gateway_app.model.entity.User;
import com.atbank.gateway_app.security.jwt.JWTProvidable;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;


public abstract class AbstractTransactionService implements EntityService<JsonElement, Integer>
{
    @Autowired
    protected TransactionCallable transactionCallable;
}
