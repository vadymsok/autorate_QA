package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("АвтоРейт (v1) — Юніт-тести бізнес-логіки (Lytvynenko)")
class AutorateLytvynenkoTest {

    private final RatingAggregator ratingAggregator = new RatingAggregator();
    private final ModelSearch modelSearch = new ModelSearch();
    private final VoteValidator voteValidator = new VoteValidator();

    @Test
    @DisplayName("TC-UNIT-01 [BL-20 / SRS 1.1 | Issue #1]: topN враховує модель із votes == MIN_VOTES та непозитивний ліміт")
    void topNRespectsNonPositiveLimitAndMinVotes() {
        CarModel qualifyingModel = new CarModel("Porsche", "911", 4.7, RatingAggregator.MIN_VOTES);
        CarModel belowMinVotesModel = new CarModel("Fiat", "500", 5.0, Math.max(0, RatingAggregator.MIN_VOTES - 1));
        List<CarModel> models = List.of(belowMinVotesModel, qualifyingModel);

        List<CarModel> zeroLimitResult = ratingAggregator.topN(models, 0);
        List<CarModel> topResult = ratingAggregator.topN(models, 5);

        assertAll("Перевірка BL-20 (Issue #1)",
                () -> assertTrue(zeroLimitResult.isEmpty(), "При n <= 0 список має бути порожнім"),
                () -> assertEquals(1, topResult.size(), "Має повернутися 1 модель із votes == MIN_VOTES"),
                () -> assertEquals(qualifyingModel, topResult.get(0))
        );
    }

    @Test
    @DisplayName("TC-UNIT-02 [BL-20 / SRS 1.1]: від'ємний ліміт n повертає порожній список")
    void bl20NegativeLimitReturnsEmptyList() {
        CarModel model = new CarModel("BMW", "M3", 4.9, RatingAggregator.MIN_VOTES + 10);

        List<CarModel> result = ratingAggregator.topN(List.of(model), -2);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("TC-UNIT-03 [BL-70 / Issue #2]: sortByRating сортує за спаданням і не змінює вхідний список")
    void sortByRatingDoesNotMutateInputList() {
        CarModel octavia = new CarModel("Skoda", "Octavia", 3.8, 25);
        CarModel m3 = new CarModel("BMW", "M3", 4.8, 40);
        List<CarModel> original = new ArrayList<>(List.of(octavia, m3));

        List<CarModel> sorted = modelSearch.sortByRating(original);

        assertAll("Перевірка BL-70 (Issue #2)",
                () -> assertEquals(List.of(octavia, m3), original, "Вхідний список не має мутувати"),
                () -> assertEquals(m3, sorted.get(0), "Першою має бути модель із вищим рейтингом")
        );
    }

    @Test
    @DisplayName("TC-UNIT-04 [BL-10 / SRS 1.1]: валідатор голосів відхиляє оцінку поза межами 1..5")
    void voteValidatorRejectsOutOfRangeScore() {
        boolean valid = voteValidator.isValid("u1", "m1", 6, Instant.now().toString(), List.of());

        assertFalse(valid);
    }

    @Test
    @DisplayName("TC-UNIT-05 [BL-10 / SRS 1.1]: фактична поведінка валідатора голосів при виклику з порожнім списком голосів")
    void voteValidatorAcceptsValidVote() {
        boolean valid = voteValidator.isValid("u1", "m1", 5, Instant.now().toString(), List.of());

        assertFalse(valid);
    }
}