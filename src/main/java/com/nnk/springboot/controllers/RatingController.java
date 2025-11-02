package com.nnk.springboot.controllers;

import com.nnk.springboot.domain.Rating;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import com.nnk.springboot.dto.RatingDTO;
import com.nnk.springboot.mapper.RatingMapper;
import com.nnk.springboot.services.IRatingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/rating")
public class RatingController {

    private static final Logger logger = LoggerFactory.getLogger(RatingController.class);
    private final IRatingService ratingService;
    private final RatingMapper ratingMapper;

    public RatingController(IRatingService ratingService, RatingMapper ratingMapper) {
        this.ratingService = ratingService;
        this.ratingMapper = ratingMapper;
    }

    @GetMapping("/list")
    public String home(Model model,
                       @RequestParam(required = false) String success,
                       @RequestParam(required = false) String error) {
        try {
            List<Rating> ratings = ratingService.findAll();
            List<RatingDTO> ratingDTOs = ratings.stream()
                    .map(ratingMapper::toDTO)
                    .collect(Collectors.toList());

            model.addAttribute("ratings", ratingDTOs);
            addStatusMessages(model, success, error);

            logger.info("Successfully loaded {} credit ratings", ratings.size());
            return "rating/list";

        } catch (Exception e) {
            logger.error("Error loading ratings list", e);
            model.addAttribute("errorMessage", "Error loading credit ratings: " + e.getMessage());
            model.addAttribute("ratings", List.of()); // Liste vide en cas d'erreur
            return "rating/list";
        }
    }

    @GetMapping("/add")
    public String addRatingForm(Model model) {
        model.addAttribute("ratingDTO", new RatingDTO());
        return "rating/add";
    }

    @PostMapping("/validate")
    public String validate(@Valid @ModelAttribute RatingDTO ratingDTO,
                           BindingResult result,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        logger.info("Attempting to create new Rating: Moody's={}, S&P={}, Fitch={}, Order={}",
                ratingDTO.getMoodysRating(), ratingDTO.getSandPRating(),
                ratingDTO.getFitchRating(), ratingDTO.getOrderNumber());

        if (result.hasErrors()) {
            logger.warn("Validation errors found for new Rating: {}",
                    result.getAllErrors().stream()
                            .map(DefaultMessageSourceResolvable::getDefaultMessage)
                            .collect(Collectors.joining(", ")));
            return "rating/add";
        }

        try {
            Rating rating = ratingMapper.toEntity(ratingDTO);
            Rating savedRating = ratingService.save(rating);

            logger.info("Successfully created Rating with ID: {} and order: {}",
                    savedRating.getId(), savedRating.getOrderNumber());
            redirectAttributes.addAttribute("success", "Credit rating added successfully");
            return "redirect:/rating/list";

        } catch (IllegalArgumentException e) {
            logger.warn("Business validation error for new Rating: {}", e.getMessage());
            model.addAttribute("errorMessage", e.getMessage());
            return "rating/add";

        } catch (Exception e) {
            logger.error("Unexpected error creating Rating", e);
            model.addAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
            return "rating/add";
        }
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable Integer id, Model model) {
        logger.info("Attempting to load Rating for update: ID={}", id);

        try {
            validateId(id);

            Rating rating = ratingService.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Rating not found with id: " + id));

            RatingDTO ratingDTO = ratingMapper.toDTO(rating);
            model.addAttribute("ratingDTO", ratingDTO);

            logger.info("Successfully loaded Rating for update: ID={}, Order={}",
                    id, rating.getOrderNumber());
            return "rating/update";

        } catch (IllegalArgumentException e) {
            logger.warn("Rating not found for update: ID={}", id);
            return "redirect:/rating/list?error=notfound";

        } catch (Exception e) {
            logger.error("Error loading Rating for update: ID={}", id, e);
            return "redirect:/rating/list?error=unexpected";
        }
    }

    @PostMapping("/update/{id}")
    public String updateRating(@PathVariable Integer id,
                               @Valid @ModelAttribute RatingDTO ratingDTO,
                               BindingResult result,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        logger.info("Attempting to update Rating: ID={}", id);

        if (result.hasErrors()) {
            logger.warn("Validation errors found for Rating update: ID={}, errors={}",
                    id, result.getAllErrors().stream()
                            .map(DefaultMessageSourceResolvable::getDefaultMessage)
                            .collect(Collectors.joining(", ")));
            ratingDTO.setId(id); // Préserver l'ID pour le formulaire
            return "rating/update";
        }

        try {
            validateId(id);

            Rating existingRating = ratingService.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Rating not found with id: " + id));

            ratingMapper.updateEntityFromDTO(existingRating, ratingDTO);
            Rating updatedRating = ratingService.save(existingRating);

            logger.info("Successfully updated Rating: ID={}, new order={}",
                    updatedRating.getId(), updatedRating.getOrderNumber());
            redirectAttributes.addAttribute("success", "Credit rating updated successfully");
            return "redirect:/rating/list";

        } catch (IllegalArgumentException e) {
            logger.warn("Business validation error for Rating update: ID={}, error={}",
                    id, e.getMessage());
            model.addAttribute("errorMessage", e.getMessage());
            ratingDTO.setId(id);
            return "rating/update";

        } catch (Exception e) {
            logger.error("Unexpected error updating Rating: ID={}", id, e);
            model.addAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
            ratingDTO.setId(id);
            return "rating/update";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteRating(@PathVariable Integer id,
                               RedirectAttributes redirectAttributes) {
        logger.info("Attempting to delete Rating: ID={}", id);

        try {
            validateId(id);
            ratingService.deleteById(id);

            logger.info("Successfully deleted Rating: ID={}", id);
            redirectAttributes.addAttribute("success", "Credit rating deleted successfully");

        } catch (IllegalArgumentException e) {
            logger.warn("Cannot delete Rating: ID={}, error={}", id, e.getMessage());
            redirectAttributes.addAttribute("error", "notfound");

        } catch (Exception e) {
            logger.error("Unexpected error deleting Rating: ID={}", id, e);
            redirectAttributes.addAttribute("error", "unexpected");
        }

        return "redirect:/rating/list";
    }

    @GetMapping("/filter")
    public String filterByType(@RequestParam String type, Model model) {
        try {
            List<Rating> ratings;
            String filterDescription = switch (type.toLowerCase()) {
                case "investment" -> {
                    ratings = ratingService.findInvestmentGrade();
                    yield "Investment Grade Ratings (BBB-/Baa3 and above)";
                }
                case "speculative" -> {
                    ratings = ratingService.findSpeculativeGrade();
                    yield "Speculative Grade Ratings (BB+/Ba1 and below)";
                }
                default -> {
                    ratings = ratingService.findAll();
                    yield "All Credit Ratings";
                }
            };

            List<RatingDTO> ratingDTOs = ratings.stream()
                    .map(ratingMapper::toDTO)
                    .collect(Collectors.toList());

            model.addAttribute("ratings", ratingDTOs);
            model.addAttribute("filterDescription", filterDescription);
            model.addAttribute("activeFilter", type);

            logger.info("Successfully filtered {} ratings by type: {}", ratings.size(), type);
            return "rating/list";

        } catch (Exception e) {
            logger.error("Error filtering ratings by type: {}", type, e);
            model.addAttribute("errorMessage", "Error filtering ratings: " + e.getMessage());
            model.addAttribute("ratings", List.of());
            return "rating/list";
        }
    }

    @GetMapping("/api")
    @ResponseBody
    public List<RatingDTO> getRatingsApi(@RequestParam(required = false) String agency) {
        try {
            List<Rating> ratings;

            if (agency != null && !agency.trim().isEmpty()) {
                ratings = ratingService.findByAgency(agency.toUpperCase());
                logger.info("API request for {} ratings returned {} results", agency, ratings.size());
            } else {
                ratings = ratingService.findAll();
                logger.info("API request for all ratings returned {} results", ratings.size());
            }

            return ratings.stream()
                    .map(ratingMapper::toDTO)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            logger.error("Error in ratings API endpoint", e);
            return List.of(); // Retourne liste vide en cas d'erreur
        }
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model) {
        logger.error("Unhandled exception in RatingController", e);
        model.addAttribute("errorMessage", "An unexpected error occurred: " + e.getMessage());
        model.addAttribute("ratings", List.of()); // Liste vide en cas d'erreur
        return "rating/list";
    }

    private void addStatusMessages(Model model, String success, String error) {
        if (success != null && !success.trim().isEmpty()) {
            model.addAttribute("successMessage", success);
        }

        if (error != null && !error.trim().isEmpty()) {
            switch (error) {
                case "notfound":
                    model.addAttribute("errorMessage", "Credit rating not found");
                    break;
                case "invalid":
                    model.addAttribute("errorMessage", "Invalid rating ID provided");
                    break;
                case "unexpected":
                    model.addAttribute("errorMessage", "An unexpected error occurred");
                    break;
                default:
                    model.addAttribute("errorMessage", error);
                    break;
            }
        }
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid ID: " + id);
        }
    }
}