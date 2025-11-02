package com.nnk.springboot.repositories;

import com.nnk.springboot.domain.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Integer> {

    List<Rating> findAllByOrderByOrderNumberAsc();

    Optional<Rating> findByOrderNumber(Integer orderNumber);

    List<Rating> findByMoodysRatingIsNotNullOrderByOrderNumberAsc();

    List<Rating> findBySandPRatingIsNotNullOrderByOrderNumberAsc();

    List<Rating> findByFitchRatingIsNotNullOrderByOrderNumberAsc();

    List<Rating> findByOrderNumberBetweenOrderByOrderNumberAsc(Integer minOrder, Integer maxOrder);

    List<Rating> findByOrderNumberGreaterThanEqualOrderByOrderNumberAsc(Integer orderNumber);

    Optional<Rating> findTopByOrderByOrderNumberDesc();

    @Query("SELECT " +
            "SUM(CASE WHEN r.orderNumber <= :maxInvestmentOrder THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN r.orderNumber > :maxInvestmentOrder THEN 1 ELSE 0 END) " +
            "FROM Rating r WHERE r.orderNumber IS NOT NULL")
    Object[] countByGradeType(Integer maxInvestmentOrder);


    @Query("SELECT r FROM Rating r WHERE " +
            "(r.moodysRating IS NOT NULL AND r.sandPRating IS NOT NULL AND " +
            "((r.moodysRating LIKE 'Aaa%' OR r.moodysRating LIKE 'Aa%' OR r.moodysRating LIKE 'A%' OR r.moodysRating LIKE 'Baa%') " +
            "AND (r.sandPRating LIKE 'BB%' OR r.sandPRating LIKE 'B%' OR r.sandPRating LIKE 'CCC%' OR r.sandPRating = 'CC' OR r.sandPRating = 'C' OR r.sandPRating = 'D')) " +
            "OR " +
            "((r.moodysRating LIKE 'Ba%' OR r.moodysRating LIKE 'B%' OR r.moodysRating LIKE 'Caa%' OR r.moodysRating = 'Ca' OR r.moodysRating = 'C') " +
            "AND (r.sandPRating LIKE 'AAA%' OR r.sandPRating LIKE 'AA%' OR r.sandPRating LIKE 'A%' OR r.sandPRating LIKE 'BBB%'))) " +
            "ORDER BY r.orderNumber ASC")
    List<Rating> findRatingsWithAgencyDivergence();


    @Query("SELECT r FROM Rating r ORDER BY r.id DESC")
    List<Rating> findRecentRatings(org.springframework.data.domain.Pageable pageable);

    boolean existsByMoodysRatingAndSandPRatingAndFitchRating(
            String moodysRating, String sandPRating, String fitchRating);
}