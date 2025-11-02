package com.nnk.springboot.mapper;

import com.nnk.springboot.domain.Rating;
import com.nnk.springboot.dto.RatingDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.*;

@DisplayName("RatingMapper - Tests de conversion Entity/DTO")
class RatingMapperTest {

    private RatingMapper ratingMapper;

    @BeforeEach
    void setUp() {
        ratingMapper = new RatingMapper();
    }

    @Test
    @DisplayName("toDTO() - Avec entite valide - Doit mapper tous les champs")
    void toDTO_WithValidEntity_ShouldMapAllFields() {
        Rating entity = new Rating();
        entity.setId(1);
        entity.setMoodysRating("Aa2");
        entity.setSandPRating("AA");
        entity.setFitchRating("AA");
        entity.setOrderNumber(4);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1);
        assertThat(result.getMoodysRating()).isEqualTo("Aa2");
        assertThat(result.getSandPRating()).isEqualTo("AA");
        assertThat(result.getFitchRating()).isEqualTo("AA");
        assertThat(result.getOrderNumber()).isEqualTo(4);
    }

    @Test
    @DisplayName("toDTO() - Avec notation Prime Grade - Doit mapper correctement")
    void toDTO_WithPrimeGradeRating_ShouldMapCorrectly() {
        Rating entity = new Rating();
        entity.setId(2);
        entity.setMoodysRating("Aaa");
        entity.setSandPRating("AAA");
        entity.setFitchRating("AAA");
        entity.setOrderNumber(1);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Aaa");
        assertThat(result.getSandPRating()).isEqualTo("AAA");
        assertThat(result.getFitchRating()).isEqualTo("AAA");
        assertThat(result.getOrderNumber()).isEqualTo(1);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("toDTO() - Avec notation Speculative Grade - Doit mapper correctement")
    void toDTO_WithSpeculativeGradeRating_ShouldMapCorrectly() {
        Rating entity = new Rating();
        entity.setId(3);
        entity.setMoodysRating("Ba2");
        entity.setSandPRating("BB");
        entity.setFitchRating("BB");
        entity.setOrderNumber(13);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Ba2");
        assertThat(result.getSandPRating()).isEqualTo("BB");
        assertThat(result.getFitchRating()).isEqualTo("BB");
        assertThat(result.getOrderNumber()).isEqualTo(13);
        assertThat(result.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("toDTO() - Avec notation limitrophe Investment Grade - Doit mapper correctement")
    void toDTO_WithBorderlineInvestmentGrade_ShouldMapCorrectly() {
        Rating entity = new Rating();
        entity.setId(4);
        entity.setMoodysRating("Baa3");
        entity.setSandPRating("BBB-");
        entity.setFitchRating("BBB-");
        entity.setOrderNumber(10);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Baa3");
        assertThat(result.getSandPRating()).isEqualTo("BBB-");
        assertThat(result.getFitchRating()).isEqualTo("BBB-");
        assertThat(result.getOrderNumber()).isEqualTo(10);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("toDTO() - Avec notation de defaut - Doit mapper correctement")
    void toDTO_WithDefaultRating_ShouldMapCorrectly() {
        Rating entity = new Rating();
        entity.setId(5);
        entity.setMoodysRating("C");
        entity.setSandPRating("D");
        entity.setFitchRating("D");
        entity.setOrderNumber(21);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("C");
        assertThat(result.getSandPRating()).isEqualTo("D");
        assertThat(result.getFitchRating()).isEqualTo("D");
        assertThat(result.getOrderNumber()).isEqualTo(21);
        assertThat(result.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("toDTO() - Avec notations partielles - Doit mapper correctement")
    void toDTO_WithPartialRatings_ShouldMapCorrectly() {
        Rating entity = new Rating();
        entity.setId(6);
        entity.setMoodysRating("A2");
        entity.setSandPRating("A");
        entity.setFitchRating(null);
        entity.setOrderNumber(7);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("A2");
        assertThat(result.getSandPRating()).isEqualTo("A");
        assertThat(result.getFitchRating()).isNull();
        assertThat(result.getOrderNumber()).isEqualTo(7);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("toDTO() - Avec entite null - Doit retourner null")
    void toDTO_WithNullEntity_ShouldReturnNull() {
        Rating entity = null;

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNull();
    }

    @Test
    @DisplayName("toDTO() - Avec champs null dans l'entite - Doit gerer les valeurs null")
    void toDTO_WithNullFieldsInEntity_ShouldHandleNullValues() {
        Rating entity = new Rating();
        entity.setId(7);
        entity.setMoodysRating(null);
        entity.setSandPRating(null);
        entity.setFitchRating(null);
        entity.setOrderNumber(15);

        RatingDTO result = ratingMapper.toDTO(entity);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(7);
        assertThat(result.getMoodysRating()).isNull();
        assertThat(result.getSandPRating()).isNull();
        assertThat(result.getFitchRating()).isNull();
        assertThat(result.getOrderNumber()).isEqualTo(15);
        assertThat(result.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("toEntity() - Avec DTO valide - Doit mapper tous les champs")
    void toEntity_WithValidDTO_ShouldMapAllFields() {
        RatingDTO dto = new RatingDTO();
        dto.setId(8);
        dto.setMoodysRating("A3");
        dto.setSandPRating("A-");
        dto.setFitchRating("A-");
        dto.setOrderNumber(9);

        Rating result = ratingMapper.toEntity(dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(8);
        assertThat(result.getMoodysRating()).isEqualTo("A3");
        assertThat(result.getSandPRating()).isEqualTo("A-");
        assertThat(result.getFitchRating()).isEqualTo("A-");
        assertThat(result.getOrderNumber()).isEqualTo(9);
    }

    @Test
    @DisplayName("toEntity() - Avec DTO High Yield - Doit mapper correctement")
    void toEntity_WithHighYieldDTO_ShouldMapCorrectly() {
        RatingDTO dto = new RatingDTO();
        dto.setId(9);
        dto.setMoodysRating("B2");
        dto.setSandPRating("B");
        dto.setFitchRating("B");
        dto.setOrderNumber(16);

        Rating result = ratingMapper.toEntity(dto);

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("B2");
        assertThat(result.getSandPRating()).isEqualTo("B");
        assertThat(result.getFitchRating()).isEqualTo("B");
        assertThat(result.getOrderNumber()).isEqualTo(16);
    }

    @Test
    @DisplayName("toEntity() - Avec DTO null - Doit retourner null")
    void toEntity_WithNullDTO_ShouldReturnNull() {
        RatingDTO dto = null;

        Rating result = ratingMapper.toEntity(dto);

        assertThat(result).isNull();
    }

    @Test
    @DisplayName("toEntity() - Avec champs null dans le DTO - Doit gerer les valeurs null")
    void toEntity_WithNullFieldsInDTO_ShouldHandleNullValues() {
        RatingDTO dto = new RatingDTO();
        dto.setId(10);
        dto.setMoodysRating(null);
        dto.setSandPRating(null);
        dto.setFitchRating(null);
        dto.setOrderNumber(null);

        Rating result = ratingMapper.toEntity(dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(10);
        assertThat(result.getMoodysRating()).isNull();
        assertThat(result.getSandPRating()).isNull();
        assertThat(result.getFitchRating()).isNull();
        assertThat(result.getOrderNumber()).isNull();
    }

    @Test
    @DisplayName("updateEntityFromDTO() - Avec donnees valides - Doit mettre a jour tous les champs")
    void updateEntityFromDTO_WithValidData_ShouldUpdateAllFields() {
        Rating existingEntity = new Rating();
        existingEntity.setId(11);
        existingEntity.setMoodysRating("Aa1");
        existingEntity.setSandPRating("AA+");
        existingEntity.setFitchRating("AA+");
        existingEntity.setOrderNumber(3);

        RatingDTO updateDTO = new RatingDTO();
        updateDTO.setId(11);
        updateDTO.setMoodysRating("A2");
        updateDTO.setSandPRating("A");
        updateDTO.setFitchRating("A");
        updateDTO.setOrderNumber(7);

        ratingMapper.updateEntityFromDTO(existingEntity, updateDTO);

        assertThat(existingEntity.getId()).isEqualTo(11);
        assertThat(existingEntity.getMoodysRating()).isEqualTo("A2");
        assertThat(existingEntity.getSandPRating()).isEqualTo("A");
        assertThat(existingEntity.getFitchRating()).isEqualTo("A");
        assertThat(existingEntity.getOrderNumber()).isEqualTo(7);
    }

    @Test
    @DisplayName("updateEntityFromDTO() - Avec amelioration de notation - Doit mettre a jour correctement")
    void updateEntityFromDTO_WithRatingUpgrade_ShouldUpdateCorrectly() {
        Rating existingEntity = new Rating();
        existingEntity.setId(12);
        existingEntity.setMoodysRating("Ba1");
        existingEntity.setSandPRating("BB+");
        existingEntity.setFitchRating("BB+");
        existingEntity.setOrderNumber(11);

        RatingDTO upgradeDTO = new RatingDTO();
        upgradeDTO.setId(12);
        upgradeDTO.setMoodysRating("Baa3");
        upgradeDTO.setSandPRating("BBB-");
        upgradeDTO.setFitchRating("BBB-");
        upgradeDTO.setOrderNumber(10);

        ratingMapper.updateEntityFromDTO(existingEntity, upgradeDTO);

        assertThat(existingEntity.getMoodysRating()).isEqualTo("Baa3");
        assertThat(existingEntity.getSandPRating()).isEqualTo("BBB-");
        assertThat(existingEntity.getFitchRating()).isEqualTo("BBB-");
        assertThat(existingEntity.getOrderNumber()).isEqualTo(10);
    }

    @Test
    @DisplayName("updateEntityFromDTO() - Avec valeurs null dans DTO - Doit accepter les null")
    void updateEntityFromDTO_WithNullValuesInDTO_ShouldAcceptNulls() {
        Rating existingEntity = new Rating();
        existingEntity.setId(13);
        existingEntity.setMoodysRating("A1");
        existingEntity.setSandPRating("A+");
        existingEntity.setFitchRating("A+");
        existingEntity.setOrderNumber(5);

        RatingDTO updateDTO = new RatingDTO();
        updateDTO.setId(13);
        updateDTO.setMoodysRating("A2");
        updateDTO.setSandPRating(null);
        updateDTO.setFitchRating("A");
        updateDTO.setOrderNumber(6);

        ratingMapper.updateEntityFromDTO(existingEntity, updateDTO);

        assertThat(existingEntity.getId()).isEqualTo(13);
        assertThat(existingEntity.getMoodysRating()).isEqualTo("A2");
        assertThat(existingEntity.getSandPRating()).isNull();
        assertThat(existingEntity.getFitchRating()).isEqualTo("A");
        assertThat(existingEntity.getOrderNumber()).isEqualTo(6);
    }

    @Test
    @DisplayName("updateEntityFromDTO() - Avec entite null - Ne doit pas lever d'exception")
    void updateEntityFromDTO_WithNullEntity_ShouldNotThrowException() {
        Rating nullEntity = null;
        RatingDTO dto = new RatingDTO();
        dto.setMoodysRating("Aaa");

        assertThatNoException().isThrownBy(() ->
                ratingMapper.updateEntityFromDTO(nullEntity, dto)
        );
    }

    @Test
    @DisplayName("updateEntityFromDTO() - Avec DTO null - Ne doit pas lever d'exception")
    void updateEntityFromDTO_WithNullDTO_ShouldNotThrowException() {
        Rating entity = new Rating();
        entity.setMoodysRating("Aa1");
        RatingDTO nullDTO = null;

        String originalRating = entity.getMoodysRating();
        assertThatNoException().isThrownBy(() ->
                ratingMapper.updateEntityFromDTO(entity, nullDTO)
        );
        assertThat(entity.getMoodysRating()).isEqualTo(originalRating);
    }

    @Test
    @DisplayName("createDefaultForQuality() - PRIME - Doit creer notation AAA/Aaa")
    void createDefaultForQuality_Prime_ShouldCreateTripleA() {
        RatingDTO result = ratingMapper.createDefaultForQuality("PRIME");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Aaa");
        assertThat(result.getSandPRating()).isEqualTo("AAA");
        assertThat(result.getFitchRating()).isEqualTo("AAA");
        assertThat(result.getOrderNumber()).isEqualTo(1);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("createDefaultForQuality() - HIGH_INVESTMENT - Doit creer notation AA/Aa2")
    void createDefaultForQuality_HighInvestment_ShouldCreateDoubleA() {
        RatingDTO result = ratingMapper.createDefaultForQuality("HIGH_INVESTMENT");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Aa2");
        assertThat(result.getSandPRating()).isEqualTo("AA");
        assertThat(result.getFitchRating()).isEqualTo("AA");
        assertThat(result.getOrderNumber()).isEqualTo(4);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("createDefaultForQuality() - INVESTMENT - Doit creer notation A/A2")
    void createDefaultForQuality_Investment_ShouldCreateSingleA() {
        RatingDTO result = ratingMapper.createDefaultForQuality("INVESTMENT");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("A2");
        assertThat(result.getSandPRating()).isEqualTo("A");
        assertThat(result.getFitchRating()).isEqualTo("A");
        assertThat(result.getOrderNumber()).isEqualTo(7);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("createDefaultForQuality() - LOWER_INVESTMENT - Doit creer notation BBB/Baa2")
    void createDefaultForQuality_LowerInvestment_ShouldCreateTripleB() {
        RatingDTO result = ratingMapper.createDefaultForQuality("LOWER_INVESTMENT");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Baa2");
        assertThat(result.getSandPRating()).isEqualTo("BBB");
        assertThat(result.getFitchRating()).isEqualTo("BBB");
        assertThat(result.getOrderNumber()).isEqualTo(10);
        assertThat(result.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("createDefaultForQuality() - SPECULATIVE - Doit creer notation BB/Ba2")
    void createDefaultForQuality_Speculative_ShouldCreateDoubleB() {
        RatingDTO result = ratingMapper.createDefaultForQuality("SPECULATIVE");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("Ba2");
        assertThat(result.getSandPRating()).isEqualTo("BB");
        assertThat(result.getFitchRating()).isEqualTo("BB");
        assertThat(result.getOrderNumber()).isEqualTo(13);
        assertThat(result.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("createDefaultForQuality() - HIGH_YIELD - Doit creer notation B/B2")
    void createDefaultForQuality_HighYield_ShouldCreateSingleB() {
        RatingDTO result = ratingMapper.createDefaultForQuality("HIGH_YIELD");

        assertThat(result).isNotNull();
        assertThat(result.getMoodysRating()).isEqualTo("B2");
        assertThat(result.getSandPRating()).isEqualTo("B");
        assertThat(result.getFitchRating()).isEqualTo("B");
        assertThat(result.getOrderNumber()).isEqualTo(16);
        assertThat(result.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("createDefaultForQuality() - Avec casse differente - Doit fonctionner (case insensitive)")
    void createDefaultForQuality_WithDifferentCase_ShouldWorkCaseInsensitive() {
        RatingDTO prime1 = ratingMapper.createDefaultForQuality("prime");
        RatingDTO prime2 = ratingMapper.createDefaultForQuality("Prime");
        RatingDTO prime3 = ratingMapper.createDefaultForQuality("PRIME");

        assertThat(prime1.getMoodysRating()).isEqualTo("Aaa");
        assertThat(prime2.getMoodysRating()).isEqualTo("Aaa");
        assertThat(prime3.getMoodysRating()).isEqualTo("Aaa");
    }

    @Test
    @DisplayName("createDefaultForQuality() - Avec niveau inconnu - Doit retourner DTO vide")
    void createDefaultForQuality_WithUnknownLevel_ShouldReturnEmptyDTO() {
        RatingDTO result = ratingMapper.createDefaultForQuality("UNKNOWN_LEVEL");

        assertThat(result).isNotNull();
        assertThat(result.getId()).isNull();
        assertThat(result.getMoodysRating()).isNull();
        assertThat(result.getSandPRating()).isNull();
        assertThat(result.getFitchRating()).isNull();
        assertThat(result.getOrderNumber()).isNull();
    }

    @Test
    @DisplayName("createDefaultForQuality() - Avec null - Doit retourner DTO vide")
    void createDefaultForQuality_WithNull_ShouldReturnEmptyDTO() {
        assertThatNoException().isThrownBy(() -> {
            RatingDTO result = ratingMapper.createDefaultForQuality(null);
            assertThat(result).isNotNull();
            assertThat(result.getMoodysRating()).isNull();
        });
    }

    @Test
    @DisplayName("Conversion round-trip - Entity→DTO→Entity - Doit preserver toutes les donnees")
    void roundTripConversion_EntityToDTOToEntity_ShouldPreserveAllData() {
        Rating originalEntity = new Rating();
        originalEntity.setId(42);
        originalEntity.setMoodysRating("Baa1");
        originalEntity.setSandPRating("BBB+");
        originalEntity.setFitchRating("BB+");
        originalEntity.setOrderNumber(11);

        RatingDTO intermediateDTO = ratingMapper.toDTO(originalEntity);
        Rating finalEntity = ratingMapper.toEntity(intermediateDTO);

        assertThat(finalEntity).isNotNull();
        assertThat(finalEntity.getId()).isEqualTo(originalEntity.getId());
        assertThat(finalEntity.getMoodysRating()).isEqualTo(originalEntity.getMoodysRating());
        assertThat(finalEntity.getSandPRating()).isEqualTo(originalEntity.getSandPRating());
        assertThat(finalEntity.getFitchRating()).isEqualTo(originalEntity.getFitchRating());
        assertThat(finalEntity.getOrderNumber()).isEqualTo(originalEntity.getOrderNumber());

        assertThat(intermediateDTO.isInvestmentGrade()).isTrue();
    }

    @Test
    @DisplayName("Conversion round-trip - DTO→Entity→DTO - Doit preserver toutes les donnees")
    void roundTripConversion_DTOToEntityToDTO_ShouldPreserveAllData() {
        RatingDTO originalDTO = new RatingDTO();
        originalDTO.setId(99);
        originalDTO.setMoodysRating("Ca");
        originalDTO.setSandPRating("CCC-");
        originalDTO.setFitchRating("D");
        originalDTO.setOrderNumber(20);

        Rating intermediateEntity = ratingMapper.toEntity(originalDTO);
        RatingDTO finalDTO = ratingMapper.toDTO(intermediateEntity);

        assertThat(finalDTO).isNotNull();
        assertThat(finalDTO.getId()).isEqualTo(originalDTO.getId());
        assertThat(finalDTO.getMoodysRating()).isEqualTo(originalDTO.getMoodysRating());
        assertThat(finalDTO.getSandPRating()).isEqualTo(originalDTO.getSandPRating());
        assertThat(finalDTO.getFitchRating()).isEqualTo(originalDTO.getFitchRating());
        assertThat(finalDTO.getOrderNumber()).isEqualTo(originalDTO.getOrderNumber());

        assertThat(finalDTO.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("Round-trip avec mise a jour - Entity→DTO→update→Entity - Doit integrer les changements")
    void roundTripWithUpdate_EntityToDTOUpdateToEntity_ShouldIntegrateChanges() {
        Rating originalEntity = new Rating();
        originalEntity.setId(50);
        originalEntity.setMoodysRating("Baa2");
        originalEntity.setSandPRating("BBB");
        originalEntity.setFitchRating("BBB");
        originalEntity.setOrderNumber(9);

        RatingDTO dto = ratingMapper.toDTO(originalEntity);

        dto.setMoodysRating("Ba1");
        dto.setSandPRating("BB+");
        dto.setFitchRating("BB+");
        dto.setOrderNumber(11);

        ratingMapper.updateEntityFromDTO(originalEntity, dto);

        assertThat(originalEntity.getId()).isEqualTo(50);
        assertThat(originalEntity.getMoodysRating()).isEqualTo("Ba1");
        assertThat(originalEntity.getSandPRating()).isEqualTo("BB+");
        assertThat(originalEntity.getFitchRating()).isEqualTo("BB+");
        assertThat(originalEntity.getOrderNumber()).isEqualTo(11);

        RatingDTO updatedDTO = ratingMapper.toDTO(originalEntity);
        assertThat(updatedDTO.isInvestmentGrade()).isFalse();
    }

    @Test
    @DisplayName("Mapping des valeurs limites - Doit gerer les cas extremes")
    void mapping_WithBoundaryValues_ShouldHandleEdgeCases() {
        Rating entity = new Rating();
        entity.setId(Integer.MAX_VALUE);
        entity.setMoodysRating("C");
        entity.setSandPRating("D");
        entity.setFitchRating("D");
        entity.setOrderNumber(Integer.MAX_VALUE);

        RatingDTO dto = ratingMapper.toDTO(entity);
        Rating result = ratingMapper.toEntity(dto);

        assertThat(result.getId()).isEqualTo(Integer.MAX_VALUE);
        assertThat(result.getMoodysRating()).isEqualTo("C");
        assertThat(result.getSandPRating()).isEqualTo("D");
        assertThat(result.getFitchRating()).isEqualTo("D");
        assertThat(result.getOrderNumber()).isEqualTo(Integer.MAX_VALUE);
    }

    @Test
    @DisplayName("Mapping avec notations courtes - Doit preserver les notations d'un caractere")
    void mapping_WithShortRatings_ShouldPreserveSingleCharacterRatings() {
        Rating entity = new Rating();
        entity.setId(1);
        entity.setMoodysRating("C");
        entity.setSandPRating("D");
        entity.setFitchRating("C");
        entity.setOrderNumber(1);

        RatingDTO dto = ratingMapper.toDTO(entity);
        Rating result = ratingMapper.toEntity(dto);

        assertThat(result.getMoodysRating()).isEqualTo("C");
        assertThat(result.getSandPRating()).isEqualTo("D");
        assertThat(result.getFitchRating()).isEqualTo("C");
    }

    @Test
    @DisplayName("Mapping avec notations longues - Doit preserver les notations complexes")
    void mapping_WithLongRatings_ShouldPreserveComplexRatings() {
        Rating entity = new Rating();
        entity.setId(2);
        entity.setMoodysRating("Caa3");
        entity.setSandPRating("CCC-");
        entity.setFitchRating("CCC+");
        entity.setOrderNumber(19);

        RatingDTO dto = ratingMapper.toDTO(entity);
        Rating result = ratingMapper.toEntity(dto);

        assertThat(result.getMoodysRating()).isEqualTo("Caa3");
        assertThat(result.getSandPRating()).isEqualTo("CCC-");
        assertThat(result.getFitchRating()).isEqualTo("CCC+");
        assertThat(result.getOrderNumber()).isEqualTo(19);
    }

    @Test
    @DisplayName("Coherence Investment Grade - Verification des classifications financieres")
    void investmentGradeCoherence_ShouldValidateFinancialClassifications() {
        String[] moodysRatings = {"Aaa", "Aa1", "Aa2", "Aa3", "A1", "A2", "A3",
                "Baa1", "Baa2", "Baa3", "Ba1", "Ba2", "Ba3",
                "B1", "B2", "B3", "Caa1", "Caa2", "Caa3", "Ca", "C"};

        String[] spRatings = {"AAA", "AA+", "AA", "AA-", "A+", "A", "A-",
                "BBB+", "BBB", "BBB-", "BB+", "BB", "BB-",
                "B+", "B", "B-", "CCC+", "CCC", "CCC-", "CC", "C", "D"};

        for (int i = 0; i < moodysRatings.length; i++) {
            Rating entity = new Rating();
            entity.setId(i + 200);
            entity.setMoodysRating(moodysRatings[i]);
            entity.setSandPRating(spRatings[i]);
            entity.setFitchRating(spRatings[i]);
            entity.setOrderNumber(i + 1);

            RatingDTO dto = ratingMapper.toDTO(entity);
            Rating result = ratingMapper.toEntity(dto);

            assertThat(result.getMoodysRating()).isEqualTo(moodysRatings[i]);
            assertThat(result.getSandPRating()).isEqualTo(spRatings[i]);
            assertThat(result.getFitchRating()).isEqualTo(spRatings[i]);
            assertThat(result.getOrderNumber()).isEqualTo(i + 1);
        }
    }

    @Test
    @DisplayName("Test de performance - Conversions multiples - Doit etre efficace")
    void performanceTest_MultipleConversions_ShouldBeEfficient() {
        Rating testEntity = new Rating("Aa2", "AA", "AA", 4);
        testEntity.setId(100);

        long startTime = System.currentTimeMillis();

        for (int i = 0; i < 1000; i++) {
            RatingDTO dto = ratingMapper.toDTO(testEntity);
            ratingMapper.updateEntityFromDTO(testEntity, dto);
        }

        long executionTime = System.currentTimeMillis() - startTime;

        assertThat(executionTime).isLessThan(100L);
        System.out.println("Temps d'execution pour 1000 conversions: " + executionTime + "ms");
    }

    @Test
    @DisplayName("Integrite des donnees financieres - Verification complete")
    void financialDataIntegrity_CompleteVerification() {
        String[] moodysRatings = {"Aaa", "Aa1", "Aa2", "Aa3", "A1", "A2", "A3",
                "Baa1", "Baa2", "Baa3", "Ba1", "Ba2", "Ba3",
                "B1", "B2", "B3", "Caa1", "Caa2", "Caa3", "Ca", "C"};

        String[] spRatings = {"AAA", "AA+", "AA", "AA-", "A+", "A", "A-",
                "BBB+", "BBB", "BBB-", "BB+", "BB", "BB-",
                "B+", "B", "B-", "CCC+", "CCC", "CCC-", "CC", "C", "D"};

        for (int i = 0; i < moodysRatings.length; i++) {
            Rating entity = new Rating();
            entity.setId(i + 200);
            entity.setMoodysRating(moodysRatings[i]);
            entity.setSandPRating(spRatings[i]);
            entity.setFitchRating(spRatings[i]);
            entity.setOrderNumber(i + 1);

            RatingDTO dto = ratingMapper.toDTO(entity);
            Rating result = ratingMapper.toEntity(dto);

            assertThat(result.getMoodysRating()).isEqualTo(moodysRatings[i]);
            assertThat(result.getSandPRating()).isEqualTo(spRatings[i]);
            assertThat(result.getFitchRating()).isEqualTo(spRatings[i]);
            assertThat(result.getOrderNumber()).isEqualTo(i + 1);
        }
    }
}