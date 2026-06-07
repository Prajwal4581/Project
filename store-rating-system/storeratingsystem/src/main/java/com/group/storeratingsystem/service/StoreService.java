package com.group.storeratingsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.group.storeratingsystem.entity.Store;
import com.group.storeratingsystem.repository.StoreRepository;

@Service
public class StoreService {

    private final StoreRepository storeRepository;

    public StoreService(StoreRepository storeRepository) {
        this.storeRepository = storeRepository;
    }

    public Store save(Store store) {
        return storeRepository.save(store);
    }

    public List<Store> getAllStores() {
        return storeRepository.findAll();
    }
}