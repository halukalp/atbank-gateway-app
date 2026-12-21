package com.atbank.gateway_app.controller;

import com.atbank.gateway_app.model.service.AbstractProductService;
import com.google.gson.JsonElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// **************4
@RequestMapping("gateway/product")
@RestController
public class ProductController
{

    // Buradan -> AbstractProductService tanimlandi.
    @Autowired
    private AbstractProductService productService;

    @GetMapping
    public ResponseEntity<List<JsonElement>> getAll()
    {

        return ResponseEntity.ok(productService.getAll());
    }

    @DeleteMapping("{id}")
    public ResponseEntity deleteById(@PathVariable(name="id") Integer productId)
    {
        productService.deleteByID(productId);

        return new ResponseEntity("Product ID " + productId + " has been deleted.", HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity save(JsonElement product)
    {
        return ResponseEntity.ok(productService.save(product));
    }
}
