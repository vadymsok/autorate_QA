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

/** BL-10, BL-20 — SRS 1.1, розділ 5. Томашук Дмитро, Test Lead. */
@Tag("unit")
@DisplayName("RatingAggregator — BL-10, BL-20 (Томашук Д.)")
class RatingAggregatorTest {
    private RatingAggregator aggregator;

    @BeforeEach
    void setUp() {
        aggregator = new RatingAggregator();
    }

    // MOD-RA-01 | ISSUE[MOD-RA-01] (#3): округлення DOWN замість HALF_UP.
    @ParameterizedTest(name = "BL-10: ({0}×{1} + {2}×{3}) / сума ваг = {4}")
    @CsvSource({"1,1,5,3,4.0", "3,1,4,3,3.8", "5,1,4,3,4.3", "5,2,3,1,4.3"})
    @DisplayName("BL-10: зважене середнє та математичне округлення")
    void weightedAverageRoundsHalfUp(int r1, int w1, int r2, int w2, double expected) {
        List<Vote> votes = List.of(new Vote("u1", "m1", r1, w1, ""),
                new Vote("u2", "m1", r2, w2, ""));
        double actual = aggregator.average(votes);
        assertEquals(expected, actual, 1e-9);
    }

    @Test
    @DisplayName("BL-10: порожній список повертає 0.0; null-колекція заборонена")
    void emptyAndNullCollectionContract() {
        assertAll("Контракт вхідної колекції",
                () -> assertEquals(0.0, aggregator.average(List.of()), 1e-9),
                () -> assertThrows(IllegalArgumentException.class, () -> aggregator.average(null)));
    }

    // MOD-RA-03 | ISSUE[MOD-RA-03] (#4): SRS 1.1 вимагає ігнорувати недопустимі голоси; v1 кидає виняток.
    @ParameterizedTest(name = "BL-10: некоректний голос {0}/{1} ігнорується")
    @CsvSource({"0,1", "6,1", "3,0", "3,4"})
    @DisplayName("BL-10: недопустимі оцінки та репутація не впливають на рейтинг")
    void invalidVotesAreIgnored(int rating, int reputation) {
        List<Vote> votes = List.of(new Vote("valid", "m1", 4, 2, ""),
                new Vote("invalid", "m1", rating, reputation, ""));
        double actual = aggregator.average(votes);
        assertEquals(4.0, actual, 1e-9);
    }

    // MOD-RA-02 | ISSUE[MOD-RA-02] (#1): виправлена SRS 1.1 задає мінімум 5, v1 пропускає вже 4 голоси.
    @ParameterizedTest(name = "BL-20: голосів {0}, у рейтингу = {1}")
    @CsvSource({"3,false", "4,false", "5,true", "6,true"})
    @DisplayName("BL-20: межа допуску до рейтингу — 5 голосів")
    void topNRequiresAtLeastFiveVotes(int votes, boolean included) {
        CarModel car = new CarModel("Audi", "A6", 4.8, votes);
        List<CarModel> actual = aggregator.topN(List.of(car), 1);
        assertEquals(included ? List.of(car) : List.of(), actual);
    }

    @Test
    @DisplayName("BL-20: рейтинг за спаданням, рівні — за назвою, максимум N")
    void topNSortsAndLimits() {
        CarModel low = new CarModel("BMW", "M3", 4.0, 8);
        CarModel z = new CarModel("Ferrari", "F40", 4.8, 9);
        CarModel a = new CarModel("audi", "A6", 4.8, 7);
        CarModel best = new CarModel("Porsche", "911", 5.0, 5);
        List<CarModel> models = List.of(low, z, a, best);
        assertEquals(List.of(best, a, z), aggregator.topN(models, 3));
    }

    @ParameterizedTest(name = "BL-20: N={0} → порожній список")
    @ValueSource(ints = {-1, 0})
    @DisplayName("BL-20: недодатний розмір Top-N")
    void topNWithNonPositiveLimitIsEmpty(int n) {
        List<CarModel> models = List.of(new CarModel("Audi", "A6", 5.0, 6));
        assertTrue(aggregator.topN(models, n).isEmpty());
    }
}
