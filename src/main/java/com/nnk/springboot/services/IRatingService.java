package com.nnk.springboot.services;

import com.nnk.springboot.domain.Rating;
import java.util.List;
import java.util.Optional;

public interface IRatingService {

    List<Rating> findAll();

    Optional<Rating> findById(Integer id);

    boolean existsById(Integer id);

    Rating save(Rating rating);

    void deleteById(Integer id);

    List<Rating> findByAgency(String agency);

    List<Rating> findByOrderRange(Integer minOrder, Integer maxOrder);

    List<Rating> findInvestmentGrade();

    List<Rating> findSpeculativeGrade();
}