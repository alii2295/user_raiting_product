package org.example.testmosofty.service;

import org.example.testmosofty.DTO.RatingDto;
import org.example.testmosofty.mapper.RatingMapper;
import org.example.testmosofty.model.Product;
import org.example.testmosofty.model.Rating;
import org.example.testmosofty.model.User;
import org.example.testmosofty.repository.ProductRepository;
import org.example.testmosofty.repository.RatingRepository;
import org.example.testmosofty.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class RatingService {
    @Autowired private RatingRepository ratingRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;

    public RatingDto addRating(RatingDto dto) {
        User u = userRepository.findById(dto.getUserId()).orElseThrow();
        Product p = productRepository.findById(dto.getProductId()).orElseThrow();
        Rating r = new Rating();
        r.setScore(dto.getScore());
        r.setComment(dto.getComment());
        r.setUser(u);
        r.setProduct(p);
        Rating saved = ratingRepository.save(r);
        return RatingMapper.toDto(saved);
    }
}
