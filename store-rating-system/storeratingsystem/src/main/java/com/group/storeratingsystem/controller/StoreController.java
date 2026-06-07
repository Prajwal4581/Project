package com.group.storeratingsystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.group.storeratingsystem.entity.Store;
import com.group.storeratingsystem.service.StoreService;

@RestController
@RequestMapping("/stores")
@CrossOrigin(origins = "http://localhost:5173")
public class StoreController {

    @Autowired
    private StoreService storeService;

    @GetMapping
    public List<Store> getAllStores() {
        return storeService.getAllStores();
    }

    @PostMapping
    public Store save(@RequestBody Store store) {
        return storeService.save(store);
    }
}