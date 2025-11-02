package com.nnk.springboot.dto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RatingDTOTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void validation_WithValidInvestmentGradeRatings_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("AAA");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Valid investment grade ratings should not produce validation errors");
    }

    @Test
    void validation_WithValidSpeculativeGradeRatings_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BB+");
        dto.setFitchRating("BB+");
        dto.setOrderNumber(11);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Valid speculative grade ratings should not produce validation errors");
    }

    @Test
    void validation_WithPartialRatings_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("A2");
        dto.setSandPRating("A");
        dto.setFitchRating(null); // Pas de notation Fitch
        dto.setOrderNumber(6);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Partial ratings should be valid");
    }

    @Test
    void validation_WithEmptyRatings_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("");
        dto.setSandPRating("");
        dto.setFitchRating("");
        dto.setOrderNumber(5);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Empty ratings should be valid (optional fields)");
    }

    @Test
    void validation_WithLowestInvestmentGrade_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Baa3");
        dto.setSandPRating("BBB-");
        dto.setFitchRating("BBB-");
        dto.setOrderNumber(12);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Lowest investment grade ratings should be valid");
    }

    @Test
    void validation_WithHighestSpeculativeGrade_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BB+");
        dto.setFitchRating("BB+");
        dto.setOrderNumber(13);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Highest speculative grade ratings should be valid");
    }

    @Test
    void validation_WithDefaultRatings_ShouldPass() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("C");
        dto.setSandPRating("D");
        dto.setFitchRating("D");
        dto.setOrderNumber(21);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), "Default ratings should be valid");
    }


    @Test
    void validation_WithInvalidMoodysFormat_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("AAA");
        dto.setSandPRating("AAA");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Invalid Moody's format should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Moody's rating must follow standard format (e.g., Aaa, Aa1, A2, Baa3, Ba1, B2, Caa1, Ca, C)")),
                "Should contain Moody's format error message");
    }

    @Test
    void validation_WithInvalidSPFormat_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("Aaa");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Invalid S&P format should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("S&P rating must follow standard format (e.g., AAA, AA+, A-, BBB, BB+, B-, CCC, D)")),
                "Should contain S&P format error message");
    }

    @Test
    void validation_WithInvalidFitchFormat_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("AAA");
        dto.setFitchRating("A1");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Invalid Fitch format should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Fitch rating must follow standard format (e.g., AAA, AA+, A-, BBB, BB+, B-, CCC, D)")),
                "Should contain Fitch format error message");
    }

    @Test
    void validation_WithInvalidOrderNumber_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("AAA");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(0);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Zero order number should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Order number must be positive")),
                "Should contain order number positive error message");
    }

    @Test
    void validation_WithNegativeOrderNumber_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("AAA");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(-1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Negative order number should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Order number must be positive")),
                "Should contain order number positive error message");
    }

    @Test
    void validation_WithTooLongMoodysRating_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("A".repeat(126));
        dto.setSandPRating("AAA");
        dto.setFitchRating("AAA");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Too long Moody's rating should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Moody's rating must be less than 125 characters")),
                "Should contain Moody's size error message");
    }

    @Test
    void validation_WithTooLongSPRating_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("A".repeat(126));
        dto.setFitchRating("AAA");
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Too long S&P rating should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("S&P rating must be less than 125 characters")),
                "Should contain S&P size error message");
    }

    @Test
    void validation_WithTooLongFitchRating_ShouldFail() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");
        dto.setSandPRating("AAA");
        dto.setFitchRating("A".repeat(126));
        dto.setOrderNumber(1);

        Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

        assertFalse(violations.isEmpty(), "Too long Fitch rating should produce validation error");
        assertTrue(violations.stream()
                        .anyMatch(v -> v.getMessage().equals("Fitch rating must be less than 125 characters")),
                "Should contain Fitch size error message");
    }


    @Test
    void noArgsConstructor_ShouldWork() {

        RatingDTO dto = new RatingDTO();

        assertNotNull(dto, "DTO should be created");
        assertNull(dto.getId(), "Id should be null");
        assertNull(dto.getMoodysRating(), "MoodysRating should be null");
        assertNull(dto.getSandPRating(), "SandPRating should be null");
        assertNull(dto.getFitchRating(), "FitchRating should be null");
        assertNull(dto.getOrderNumber(), "OrderNumber should be null");
    }

    @Test
    void constructor_WithThreeRatings_ShouldSetFields() {

        String moodysRating = "A1";
        String sandPRating = "A+";
        String fitchRating = "A+";

        RatingDTO dto = new RatingDTO(moodysRating, sandPRating, fitchRating);

        assertEquals(moodysRating, dto.getMoodysRating(), "MoodysRating should be set correctly");
        assertEquals(sandPRating, dto.getSandPRating(), "SandPRating should be set correctly");
        assertEquals(fitchRating, dto.getFitchRating(), "FitchRating should be set correctly");
        assertNull(dto.getId(), "Id should be null");
        assertNull(dto.getOrderNumber(), "OrderNumber should be null");
    }

    @Test
    void constructor_WithFourParameters_ShouldSetFields() {

        String moodysRating = "Baa2";
        String sandPRating = "BBB";
        String fitchRating = "BBB";
        Integer orderNumber = 9;

        RatingDTO dto = new RatingDTO(moodysRating, sandPRating, fitchRating, orderNumber);

        assertEquals(moodysRating, dto.getMoodysRating(), "MoodysRating should be set correctly");
        assertEquals(sandPRating, dto.getSandPRating(), "SandPRating should be set correctly");
        assertEquals(fitchRating, dto.getFitchRating(), "FitchRating should be set correctly");
        assertEquals(orderNumber, dto.getOrderNumber(), "OrderNumber should be set correctly");
        assertNull(dto.getId(), "Id should be null");
    }

    @Test
    void allArgsConstructor_ShouldSetAllFields() {
        Integer id = 1;
        String moodysRating = "Ba2";
        String sandPRating = "BB";
        String fitchRating = "BB";
        Integer orderNumber = 14;

        RatingDTO dto = new RatingDTO(id, moodysRating, sandPRating, fitchRating, orderNumber);

        assertEquals(id, dto.getId(), "Id should be set correctly");
        assertEquals(moodysRating, dto.getMoodysRating(), "MoodysRating should be set correctly");
        assertEquals(sandPRating, dto.getSandPRating(), "SandPRating should be set correctly");
        assertEquals(fitchRating, dto.getFitchRating(), "FitchRating should be set correctly");
        assertEquals(orderNumber, dto.getOrderNumber(), "OrderNumber should be set correctly");
    }


    @Test
    void isInvestmentGrade_WithAllInvestmentGradeRatings_ShouldReturnTrue() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("A2");
        dto.setSandPRating("A");
        dto.setFitchRating("A");

        assertTrue(dto.isInvestmentGrade(), "Should be Investment Grade when all ratings are IG");
    }

    @Test
    void isInvestmentGrade_WithOnlyMoodysInvestmentGrade_ShouldReturnTrue() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Baa3");
        dto.setSandPRating("BB+");
        dto.setFitchRating("BB+");

        assertTrue(dto.isInvestmentGrade(), "Should be Investment Grade when any rating is IG");
    }

    @Test
    void isInvestmentGrade_WithOnlySPInvestmentGrade_ShouldReturnTrue() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BBB-");
        dto.setFitchRating("BB+");

        assertTrue(dto.isInvestmentGrade(), "Should be Investment Grade when S&P is IG");
    }

    @Test
    void isInvestmentGrade_WithOnlyFitchInvestmentGrade_ShouldReturnTrue() {

        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BB+");
        dto.setFitchRating("BBB");

        assertTrue(dto.isInvestmentGrade(), "Should be Investment Grade when Fitch is IG");
    }

    @Test
    void isInvestmentGrade_WithAllSpeculativeGradeRatings_ShouldReturnFalse() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba2");
        dto.setSandPRating("BB");
        dto.setFitchRating("BB");


        assertFalse(dto.isInvestmentGrade(), "Should be Speculative Grade when all ratings are SG");
    }

    @Test
    void isInvestmentGrade_WithNullRatings_ShouldReturnFalse() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating(null);
        dto.setSandPRating(null);
        dto.setFitchRating(null);


        assertFalse(dto.isInvestmentGrade(), "Should return false when all ratings are null");
    }

    @Test
    void isInvestmentGrade_WithEmptyRatings_ShouldReturnFalse() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("");
        dto.setSandPRating("");
        dto.setFitchRating("");


        assertFalse(dto.isInvestmentGrade(), "Should return false when all ratings are empty");
    }


    @Test
    void validation_WithValidMoodysRatings_ShouldPass() {
        String[] validMoodysRatings = {
                "Aaa", "Aa1", "Aa2", "Aa3", "A1", "A2", "A3",
                "Baa1", "Baa2", "Baa3", "Ba1", "Ba2", "Ba3",
                "B1", "B2", "B3", "Caa1", "Caa2", "Caa3", "Ca", "C"
        };

        for (String rating : validMoodysRatings) {
            RatingDTO dto = new RatingDTO();
            dto.setMoodysRating(rating);
            dto.setOrderNumber(1);

            Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

            assertTrue(violations.isEmpty(),
                    "Valid Moody's rating '" + rating + "' should not produce validation errors");
        }
    }

    @Test
    void validation_WithValidSPRatings_ShouldPass() {
        String[] validSPRatings = {
                "AAA", "AA+", "AA", "AA-", "A+", "A", "A-",
                "BBB+", "BBB", "BBB-", "BB+", "BB", "BB-",
                "B+", "B", "B-", "CCC+", "CCC", "CCC-", "CC", "C", "D"
        };

        for (String rating : validSPRatings) {
            RatingDTO dto = new RatingDTO();
            dto.setSandPRating(rating);
            dto.setOrderNumber(1);

            Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

            assertTrue(violations.isEmpty(),
                    "Valid S&P rating '" + rating + "' should not produce validation errors");
        }
    }

    @Test
    void validation_WithValidFitchRatings_ShouldPass() {
        String[] validFitchRatings = {
                "AAA", "AA+", "AA", "AA-", "A+", "A", "A-",
                "BBB+", "BBB", "BBB-", "BB+", "BB", "BB-",
                "B+", "B", "B-", "CCC+", "CCC", "CCC-", "CC", "C", "D"
        };

        for (String rating : validFitchRatings) {
            RatingDTO dto = new RatingDTO();
            dto.setFitchRating(rating);
            dto.setOrderNumber(1);

            Set<ConstraintViolation<RatingDTO>> violations = validator.validate(dto);

            assertTrue(violations.isEmpty(),
                    "Valid Fitch rating '" + rating + "' should not produce validation errors");
        }
    }


    @Test
    void isInvestmentGrade_WithBorderlineMoodysRatings_ShouldBeCorrect() {
        assertTrue(new RatingDTO("Baa3", null, null).isInvestmentGrade(),
                "Baa3 should be Investment Grade (lowest IG for Moody's)");
        assertFalse(new RatingDTO("Ba1", null, null).isInvestmentGrade(),
                "Ba1 should be Speculative Grade (highest SG for Moody's)");
    }

    @Test
    void isInvestmentGrade_WithBorderlineSPRatings_ShouldBeCorrect() {
        assertTrue(new RatingDTO(null, "BBB-", null).isInvestmentGrade(),
                "BBB- should be Investment Grade (lowest IG for S&P)");
        assertFalse(new RatingDTO(null, "BB+", null).isInvestmentGrade(),
                "BB+ should be Speculative Grade (highest SG for S&P)");
    }

    @Test
    void isInvestmentGrade_WithBorderlineFitchRatings_ShouldBeCorrect() {
        assertTrue(new RatingDTO(null, null, "BBB-").isInvestmentGrade(),
                "BBB- should be Investment Grade (lowest IG for Fitch)");
        assertFalse(new RatingDTO(null, null, "BB+").isInvestmentGrade(),
                "BB+ should be Speculative Grade (highest SG for Fitch)");
    }

    @Test
    void isInvestmentGrade_WithMixedBorderlineRatings_ShouldReturnTrue() {
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BBB-");
        dto.setFitchRating("BB+");

        assertTrue(dto.isInvestmentGrade(),
                "Should be Investment Grade when at least one rating is IG");
    }
}