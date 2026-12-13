package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/** BL-30, BL-40, BL-50, BL-80 — SRS 1.1, §5. Test Analyst: Арсен Тарасюк. */
@Tag("unit")
@DisplayName("VoteValidator — юніт-тести бізнес-логіки (Тарасюк А.)")
class VoteValidatorTest {
    private VoteValidator validator;

    @BeforeEach
    void setUp() {
        validator = new VoteValidator();
    }

    @Test
    @DisplayName("BL-30: повторний голос за ту саму модель відхиляється")
    void duplicateVoteForSameModelIsRejected() {
        List<Vote> existing = List.of(new Vote("u1", "m1", 4, 2, ""));
        List<String> errors = validator.validate("u1", "m1", 4, "", existing);
        assertEquals(List.of("повторний голос"), errors);
    }

    // MOD-VV-01 | ISSUE[MOD-VV-01] (#5): v1 порівнює лише userId, ігноруючи modelId.
    @ParameterizedTest(name = "BL-30: user={0}, model={1} — нова пара дозволена")
    @CsvSource({"u1,m2", "u2,m1"})
    @DisplayName("BL-30: інша модель або інший користувач не є дублікатом")
    void distinctUserModelPairIsAccepted(String userId, String modelId) {
        List<Vote> existing = List.of(new Vote("u1", "m1", 4, 2, ""));
        List<String> errors = validator.validate(userId, modelId, 4, "", existing);
        assertTrue(errors.isEmpty(), () -> "Неочікувані помилки: " + errors);
    }

    // MOD-VV-02 | ISSUE[MOD-VV-02] (#6): v1 відхиляє допустиму верхню межу rating=5.
    @ParameterizedTest(name = "BL-40: оцінка {0}, допустима = {1}")
    @CsvSource({"0,false", "1,true", "4,true", "5,true", "6,false"})
    @DisplayName("BL-40: оцінка від 1 до 5 включно")
    void ratingBoundaries(int rating, boolean valid) {
        List<String> errors = validator.validate("u1", "m1", rating, "", List.of());
        List<String> expected = valid ? List.of() : List.of("оцінка поза межами 1..5");
        assertEquals(expected, errors);
    }

    @ParameterizedTest(name = "BL-50: коментар довжиною {0}")
    @ValueSource(ints = {0, 199, 200, 201})
    @DisplayName("BL-50: порожній коментар дозволено; максимум 200 символів")
    void commentLengthBoundaries(int length) {
        String comment = "а".repeat(length);
        List<String> errors = validator.validate("u1", "m1", 4, comment, List.of());
        List<String> expected = length <= 200 ? List.of() : List.of("коментар задовгий");
        assertEquals(expected, errors);
    }

    @ParameterizedTest(name = "BL-80: {0}, заборонено = {1}")
    @CsvSource({
        "'Це SPAM!',true",
        "'Це ScAm.',true",
        "'Visit CASINO',true",
        "'Це КАЗИНО!',true",
        "'spammy',false",
        "'Звичайний коментар',false",
        "'',false"
    })
    @DisplayName("BL-80: стоп-слова незалежно від регістру, окремі слова")
    void stopWordsAreValidated(String comment, boolean blocked) {
        List<String> errors = validator.validate("u1", "m1", 4, comment, List.of());
        List<String> expected = blocked ? List.of("недопустиме слово") : List.of();
        assertAll(
            () -> assertEquals(blocked, validator.containsStopWord(comment)),
            () -> assertEquals(expected, errors)
        );
    }

    @Test
    @DisplayName("BL-30/BL-80: null для обов'язкових аргументів заборонено; власний стоп-список")
    void requiredArgumentsAndCustomStopWords() {
        VoteValidator custom = new VoteValidator(List.of("BAN"));
        assertAll(
            () -> assertThrows(IllegalArgumentException.class,
                    () -> validator.validate(null, "m1", 4, "", List.of())),
            () -> assertThrows(IllegalArgumentException.class,
                    () -> validator.validate("u1", null, 4, "", List.of())),
            () -> assertThrows(IllegalArgumentException.class,
                    () -> validator.validate("u1", "m1", 4, "", null)),
            () -> assertThrows(IllegalArgumentException.class, () -> new VoteValidator(null)),
            () -> assertTrue(custom.containsStopWord("ban!")),
            () -> assertFalse(custom.containsStopWord("banana")),
            () -> assertEquals(List.of("недопустиме слово"),
                    custom.validate("u1", "m1", 4, "ban!", List.of()))
        );
    }
}
