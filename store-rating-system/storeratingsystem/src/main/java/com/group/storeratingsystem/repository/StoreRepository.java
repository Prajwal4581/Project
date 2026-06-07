package com.group.storeratingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.group.storeratingsystem.entity.Store;

public interface StoreRepository extends JpaRepository<Store, Long> {

}