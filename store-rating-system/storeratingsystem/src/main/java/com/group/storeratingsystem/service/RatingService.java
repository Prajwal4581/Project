package com.group.storeratingsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.group.storeratingsystem.entity.Rating;
import com.group.storeratingsystem.repository.RatingRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    public Rating save(Rating rating) {
        return ratingRepository.save(rating);
    }

    public List<Rating> getAllRatings() {
        return ratingRepository.findAll();
    }
    
    
}