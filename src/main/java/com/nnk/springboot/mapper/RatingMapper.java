package com.nnk.springboot.mapper;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.dto.RatingDTO;
import org.springframework.stereotype.Component;

@Component
public class RatingMapper implements IEntityMapper<Rating, RatingDTO> {

    public RatingDTO toDTO(Rating rating) {
        if (rating == null) {
            return null;
        }

        RatingDTO dto = new RatingDTO();
        dto.setId(rating.getId());
        dto.setMoodysRating(rating.getMoodysRating());
        dto.setSandPRating(rating.getSandPRating());
        dto.setFitchRating(rating.getFitchRating());
        dto.setOrderNumber(rating.getOrderNumber());

        return dto;
    }

    public Rating toEntity(RatingDTO dto) {
        if (dto == null) {
            return null;
        }

        Rating rating = new Rating();
        rating.setId(dto.getId());
        rating.setMoodysRating(dto.getMoodysRating());
        rating.setSandPRating(dto.getSandPRating());
        rating.setFitchRating(dto.getFitchRating());
        rating.setOrderNumber(dto.getOrderNumber());

        return rating;
    }

    public void updateEntityFromDTO(Rating existingRating, RatingDTO dto) {
        if (existingRating == null || dto == null) {
            return;
        }

        existingRating.setMoodysRating(dto.getMoodysRating());
        existingRating.setSandPRating(dto.getSandPRating());
        existingRating.setFitchRating(dto.getFitchRating());
        existingRating.setOrderNumber(dto.getOrderNumber());
    }

    public RatingDTO createDefaultForQuality(String qualityLevel) {
        if (qualityLevel == null) {
            return new RatingDTO();
        }

        switch (qualityLevel.toUpperCase()) {
            case "PRIME":
                return new RatingDTO("Aaa", "AAA", "AAA", 1);
            case "HIGH_INVESTMENT":
                return new RatingDTO("Aa2", "AA", "AA", 4);
            case "INVESTMENT":
                return new RatingDTO("A2", "A", "A", 7);
            case "LOWER_INVESTMENT":
                return new RatingDTO("Baa2", "BBB", "BBB", 10);
            case "SPECULATIVE":
                return new RatingDTO("Ba2", "BB", "BB", 13);
            case "HIGH_YIELD":
                return new RatingDTO("B2", "B", "B", 16);
            default:
                return new RatingDTO();
        }
    }
}