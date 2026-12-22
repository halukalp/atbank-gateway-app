package com.atbank.gateway_app.controller;

import com.atbank.gateway_app.model.service.AbstractTransactionService;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("gateway/transaction")
@RestController
public class TransactionController
{
    @Autowired
    private AbstractTransactionService transactionService;

    @GetMapping
    public ResponseEntity<Object> getAll()
    {
        List<JsonElement> transactionList = transactionService.getAll();

        return !transactionList.isEmpty()
                ? ResponseEntity.ok(transactionList)
                : new ResponseEntity<>("Transaction list is empty", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody JsonElement transaction)
    {
        JsonElement savedTransaction = transactionService.insert(transaction);

        return savedTransaction != null
                ? new ResponseEntity<>(savedTransaction, HttpStatus.OK)
                : new ResponseEntity<>("Transaction is null", HttpStatus.OK);
    }
}
