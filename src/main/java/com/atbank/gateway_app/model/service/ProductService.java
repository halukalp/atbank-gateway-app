package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.channel.utility.RetrofitUtil;
import com.google.gson.JsonElement;
import org.springframework.stereotype.Service;
import retrofit2.Call;


import java.util.List;

// **************7
// Burada, ProductService islemleri tanimlanir.
// Devaminda -> tekrara engel olmak icin RetrofitUtil tanimlandi.
@Service
public class ProductService extends AbstractProductService
{

    @Override
    public List<JsonElement> getAll()
    {
        Call<List<JsonElement>> requestGetAllProduct = productCallable.getAll();

        return RetrofitUtil.callGenericBlock(requestGetAllProduct);
    }

    @Override
    public JsonElement insert(JsonElement entity)
    {
        Call<JsonElement> requestInsertProduct = productCallable.save(entity);

        return RetrofitUtil.callGenericBlock(requestInsertProduct);
    }

}
