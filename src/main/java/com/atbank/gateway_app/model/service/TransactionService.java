package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.channel.utility.RetrofitUtil;
import com.google.gson.JsonElement;
import org.springframework.stereotype.Service;
import retrofit2.Call;


import java.util.List;

@Service
public class TransactionService extends AbstractTransactionService
{
    @Override
    public List<JsonElement> getAll()
    {
        Call<List<JsonElement>> requestGetAllTransaction = transactionCallable.getAll();

        return RetrofitUtil.callGenericBlock(requestGetAllTransaction);
    }

    @Override
    public JsonElement insert(JsonElement entity)
    {
        return null;
    }

}
