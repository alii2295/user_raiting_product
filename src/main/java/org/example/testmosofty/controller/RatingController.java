package org.example.testmosofty.controller;

import org.example.testmosofty.DTO.RatingDto;
import org.example.testmosofty.service.RatingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/ratings")
public class RatingController {
    @Autowired private RatingService ratingService;

    @PostMapping
    public RatingDto add(@RequestBody RatingDto dto) {
        return ratingService.addRating(dto);
    }
}
