package com.atbank.gateway_app.controller;

import com.atbank.gateway_app.model.service.AbstractProductService;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// **************4
/*
    Product uygulamasindan gelen bilgi, burada yani 6070 portu uzerinden gosterilecek.
    Bu Controller sinifi bunu yapar. Fark: Varlik sinifi yerine JsonElement yazilir.
    Devaminda -> AbstractProductService tanimlandi.
 */
@RequestMapping("gateway/product")
@RestController
public class ProductController
{
    @Autowired
    private AbstractProductService productService;

    @GetMapping
    public ResponseEntity<Object> getAll()
    {
        List<JsonElement> productList = productService.getAll();

        return !productList.isEmpty()
                ? ResponseEntity.ok(productList)
                : new ResponseEntity<>("Product list is empty", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody JsonElement product)
    {
        JsonElement savedProduct = productService.insert(product);

        return savedProduct != null
                ? new ResponseEntity<>(savedProduct, HttpStatus.OK)
                : new ResponseEntity<>("Product is null", HttpStatus.OK);
    }
}
