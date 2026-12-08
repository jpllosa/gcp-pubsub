package com.blogspot.jpllosa.controller;

import com.blogspot.jpllosa.model.Store;
import com.blogspot.jpllosa.service.StoreReader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/stores")
public class StoreController {

    private final StoreReader storeReader;

    public StoreController(StoreReader storeReader) {
        this.storeReader = storeReader;
    }

    @GetMapping
    public List<Store> getStores() {
        return storeReader.getStores();
    }
}