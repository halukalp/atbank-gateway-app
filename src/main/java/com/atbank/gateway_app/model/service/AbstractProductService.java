package com.atbank.gateway_app.model.service;

import com.atbank.gateway_app.channel.model.ProductCallable;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;

// **************5
// Devaminda -> ProductCallable
public abstract class AbstractProductService implements EntityService<JsonElement, Integer>
{
    // Devaminda -> ProductCallable tanimi yapildi.
    @Autowired
    protected ProductCallable productCallable;
}
