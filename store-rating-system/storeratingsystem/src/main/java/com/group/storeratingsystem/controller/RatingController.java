package com.group.storeratingsystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.group.storeratingsystem.entity.Rating;
import com.group.storeratingsystem.service.RatingService;

@RestController
@RequestMapping("/ratings")
@CrossOrigin("*")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    @PostMapping
    public Rating save(@RequestBody Rating rating) {
        return ratingService.save(rating);
    }

    @GetMapping
    public List<Rating> getAllRatings() {
        return ratingService.getAllRatings();
    }
}