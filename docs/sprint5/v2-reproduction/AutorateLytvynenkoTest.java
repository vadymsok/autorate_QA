package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("АвтоРейт — юніт-тести бізнес-логіки (Литвиненко А)")
class AutorateLytvynenkoTest {

    private RatingAggregator aggregator;
    private VoteValidator validator;
    private ModelSearch search;

    @BeforeEach
    void setUp() {
        aggregator = new RatingAggregator();
        validator = new VoteValidator();
        search = new ModelSearch();
    }

    // MOD-RA-03 | ISSUE[MOD-RA-03] (#4): invalid votes must be ignored (SRS 1.1).
    @Test
    @DisplayName("BL-10: недопустимі оцінки/репутація не змінюють середнє")
    void averageIgnoresInvalidInputs() {
        List<Vote> votes = List.of(new Vote("u1", "m1", 4, 2, ""),
                new Vote("u2", "m1", 6, 1, ""), new Vote("u3", "m1", 4, 0, ""));
        assertEquals(4.0, aggregator.average(votes), 1e-9);
    }

    // MOD-RA-02 | ISSUE[MOD-RA-02] (#1): minimum 5 votes in SRS 1.1, not the v1 constant.
    @Test
    @DisplayName("BL-20: topN відсіює 4 голоси, включає 5 і повертає порожньо при N <= 0")
    void topNRespectsNonPositiveLimitAndMinVotes() {
        CarModel qualifying = new CarModel("Porsche", "911", 4.9, 5);
        CarModel below = new CarModel("Audi", "R8", 5.0, 4);
        List<CarModel> models = List.of(below, qualifying);
        assertAll(
                () -> assertEquals(List.of(), aggregator.topN(models, 0)),
                () -> assertEquals(List.of(), aggregator.topN(models, -2)),
                () -> assertEquals(List.of(qualifying), aggregator.topN(models, 5))
        );
    }

    @Test
    @DisplayName("BL-30 / BL-50: повторний голос та коментар > 200 символів фіксуються у списку помилок")
    void duplicateVoteAndLongCommentValidation() {

        Vote previousVote = new Vote("user-1", "model-10", 4, 2, "добре");
        String tooLongComment = "a".repeat(201);

        List<String> errors = validator.validate(
                "user-1",
                "model-10",
                4,
                tooLongComment,
                List.of(previousVote)
        );

        assertAll(
                () -> assertEquals(2, errors.size()),
                () -> assertTrue(errors.contains("повторний голос")),
                () -> assertTrue(errors.contains("коментар задовгий"))
        );
    }

    // MOD-MS-02 | ISSUE[MOD-MS-02] (#2): v1 sorts in ascending order.
    @Test
    @DisplayName("BL-70: sortByRating повертає новий відсортований список і не змінює вхідний список")
    void sortByRatingDoesNotMutateInputList() {

        CarModel low = new CarModel("Skoda", "Octavia", 3.8, 10);
        CarModel high = new CarModel("BMW", "M3", 4.8, 25);
        List<CarModel> original = new ArrayList<>(List.of(low, high));

        List<CarModel> sorted = search.sortByRating(original);

        assertAll(
                () -> assertNotSame(original, sorted),
                () -> assertEquals(List.of(low, high), original),
                () -> assertEquals(List.of(high, low), sorted)
        );
    }

    @ParameterizedTest(name = "BL-80: стоп-слово \"{0}\" виявляється незалежно від регістру")
    @CsvSource({
            "SPAM",
            "Scam",
            "КАЗИНО",
            "CaSiNo"
    })
    @DisplayName("BL-80: перевірка стоп-слів у коментарі та виняток при null у конструкторі")
    void stopWordsDetectionAndNullCollectionException(String word) {
        assertTrue(validator.containsStopWord("Це точно " + word + " лінк"));
        assertThrows(IllegalArgumentException.class, () -> new VoteValidator(null));
    }
}
