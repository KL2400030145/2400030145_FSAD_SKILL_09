package com.springexception.controller;

import com.springexception.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @GetMapping("/product/{id}")
    public String getProduct(@PathVariable int id){

        if(id != 1){
            throw new ResourceNotFoundException("Product not found");
        }

        return "Product Found";
    }

}