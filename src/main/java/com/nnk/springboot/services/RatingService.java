package com.nnk.springboot.services;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.repositories.RatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;


@Service
@Transactional
public class RatingService implements IRatingService {

    private static final Logger logger = LoggerFactory.getLogger(RatingService.class);

    private final RatingRepository ratingRepository;

    public RatingService(RatingRepository ratingRepository) {
        this.ratingRepository = ratingRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rating> findAll() {
        return ratingRepository.findAllByOrderByOrderNumberAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Rating> findById(Integer id) {
        if (id == null || id <= 0) {
            return Optional.empty();
        }
        return ratingRepository.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Integer id) {
        if (id == null || id <= 0) {
            return false;
        }
        return ratingRepository.existsById(id);
    }

    @Override
    public Rating save(Rating rating) {
        validateRating(rating);

        // Auto-attribution du numéro d'ordre si absent pour nouvelle notation
        if (rating.getId() == null && rating.getOrderNumber() == null) {
            rating.setOrderNumber(generateNextOrderNumber());
        }

        // Validation de l'unicité du numéro d'ordre
        validateOrderNumberUniqueness(rating);

        return ratingRepository.save(rating);
    }

    @Override
    public void deleteById(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid ID for deletion");
        }

        if (!ratingRepository.existsById(id)) {
            throw new IllegalArgumentException("Rating not found with id: " + id);
        }

        ratingRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rating> findByAgency(String agency) {
        if (agency == null || agency.trim().isEmpty()) {
            return List.of();
        }

        switch (agency.toUpperCase()) {
            case "MOODYS":
                return ratingRepository.findByMoodysRatingIsNotNullOrderByOrderNumberAsc();
            case "SP":
                return ratingRepository.findBySandPRatingIsNotNullOrderByOrderNumberAsc();
            case "FITCH":
                return ratingRepository.findByFitchRatingIsNotNullOrderByOrderNumberAsc();
            default:
                return List.of();
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rating> findByOrderRange(Integer minOrder, Integer maxOrder) {
        if (minOrder == null || maxOrder == null || minOrder > maxOrder) {
            return List.of();
        }
        return ratingRepository.findByOrderNumberBetweenOrderByOrderNumberAsc(minOrder, maxOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rating> findInvestmentGrade() {
        // Investment Grade: typiquement ordre 1 à 12 (AAA/Aaa à BBB-/Baa3)
        return findByOrderRange(1, 12);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Rating> findSpeculativeGrade() {
        // Speculative Grade: typiquement ordre 13+ (BB+/Ba1 et en-dessous)
        return ratingRepository.findByOrderNumberGreaterThanEqualOrderByOrderNumberAsc(13);
    }

    private void validateRating(Rating rating) {
        if (rating == null) {
            throw new IllegalArgumentException("Rating cannot be null");
        }

        // Au moins une notation doit être présente
        if (isAllRatingsEmpty(rating)) {
            throw new IllegalArgumentException("At least one rating agency notation must be provided");
        }

        // Validation des formats individuels
        validateMoodysFormat(rating.getMoodysRating());
        validateSPFormat(rating.getSandPRating());
        validateFitchFormat(rating.getFitchRating());

        // Validation de la cohérence inter-agences
        validateRatingConsistency(rating);

        // Validation du numéro d'ordre
        if (rating.getOrderNumber() != null && rating.getOrderNumber() <= 0) {
            throw new IllegalArgumentException("Order number must be positive");
        }
    }

    private boolean isAllRatingsEmpty(Rating rating) {
        return (rating.getMoodysRating() == null || rating.getMoodysRating().trim().isEmpty()) &&
                (rating.getSandPRating() == null || rating.getSandPRating().trim().isEmpty()) &&
                (rating.getFitchRating() == null || rating.getFitchRating().trim().isEmpty());
    }

    private void validateMoodysFormat(String rating) {
        if (rating != null && !rating.trim().isEmpty()) {
            if (!rating.matches("^(Aaa|Aa[1-3]|A[1-3]|Baa[1-3]|Ba[1-3]|B[1-3]|Caa[1-3]|Ca|C)$")) {
                throw new IllegalArgumentException("Invalid Moody's rating format: " + rating);
            }
        }
    }

    private void validateSPFormat(String rating) {
        if (rating != null && !rating.trim().isEmpty()) {
            if (!rating.matches("^(AAA|AA[+-]?|A[+-]?|BBB[+-]?|BB[+-]?|B[+-]?|CCC[+-]?|CC|C|D)$")) {
                throw new IllegalArgumentException("Invalid S&P rating format: " + rating);
            }
        }
    }

    private void validateFitchFormat(String rating) {
        if (rating != null && !rating.trim().isEmpty()) {
            if (!rating.matches("^(AAA|AA[+-]?|A[+-]?|BBB[+-]?|BB[+-]?|B[+-]?|CCC[+-]?|CC|C|D)$")) {
                throw new IllegalArgumentException("Invalid Fitch rating format: " + rating);
            }
        }
    }

    private void validateRatingConsistency(Rating rating) {
        // Implémentation simplifiée - pourrait être étendue avec une table de correspondance complète
        boolean hasInvestmentGrade = false;
        boolean hasSpeculativeGrade = false;

        if (rating.getMoodysRating() != null && !rating.getMoodysRating().trim().isEmpty()) {
            hasInvestmentGrade |= isInvestmentGradeMoodys(rating.getMoodysRating());
            hasSpeculativeGrade |= !isInvestmentGradeMoodys(rating.getMoodysRating());
        }

        if (rating.getSandPRating() != null && !rating.getSandPRating().trim().isEmpty()) {
            hasInvestmentGrade |= isInvestmentGradeSP(rating.getSandPRating());
            hasSpeculativeGrade |= !isInvestmentGradeSP(rating.getSandPRating());
        }

        if (rating.getFitchRating() != null && !rating.getFitchRating().trim().isEmpty()) {
            hasInvestmentGrade |= isInvestmentGradeFitch(rating.getFitchRating());
            hasSpeculativeGrade |= !isInvestmentGradeFitch(rating.getFitchRating());
        }

        if (hasInvestmentGrade && hasSpeculativeGrade) {
            // Log warning mais n'empêche pas la sauvegarde car les divergences existent
            logger.warn("Inconsistent ratings between agencies for this rating");
        }
    }

    private boolean isInvestmentGradeMoodys(String rating) {
        return rating.matches("^(Aaa|Aa[1-3]|A[1-3]|Baa[1-3])$");
    }

    private boolean isInvestmentGradeSP(String rating) {
        return rating.matches("^(AAA|AA[+-]?|A[+-]?|BBB[+-]?)$");
    }

    private boolean isInvestmentGradeFitch(String rating) {
        return rating.matches("^(AAA|AA[+-]?|A[+-]?|BBB[+-]?)$");
    }

    private void validateOrderNumberUniqueness(Rating rating) {
        if (rating.getOrderNumber() != null) {
            Optional<Rating> existingWithSameOrder = ratingRepository.findByOrderNumber(rating.getOrderNumber());
            if (existingWithSameOrder.isPresent() &&
                    !existingWithSameOrder.get().getId().equals(rating.getId())) {
                throw new IllegalArgumentException("Order number " + rating.getOrderNumber() +
                        " already exists. Each rating must have a unique order number.");
            }
        }
    }

    private Integer generateNextOrderNumber() {
        Optional<Rating> lastRating = ratingRepository.findTopByOrderByOrderNumberDesc();
        return lastRating.map(rating -> rating.getOrderNumber() + 1).orElse(1);
    }
}