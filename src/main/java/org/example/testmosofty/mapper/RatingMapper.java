package org.example.testmosofty.mapper;


import org.example.testmosofty.DTO.RatingDto;
import org.example.testmosofty.model.Rating;

public class RatingMapper {
    public static RatingDto toDto(Rating r) {
        if (r == null) return null;
        RatingDto d = new RatingDto();
        d.setId(r.getId());
        d.setScore(r.getScore());
        d.setComment(r.getComment());
        d.setUserId(r.getUser() != null ? r.getUser().getId() : null);
        d.setProductId(r.getProduct() != null ? r.getProduct().getId() : null);
        return d;
    }
}
