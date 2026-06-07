package com.group.storeratingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.group.storeratingsystem.entity.Rating;

public interface RatingRepository extends JpaRepository<Rating, Long> {

}