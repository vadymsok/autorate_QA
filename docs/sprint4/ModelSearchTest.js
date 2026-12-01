package ua.kpi.tzyapz.autorate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ModelSearch — юніт-тести пошуку (BL-60) та сортування (BL-70) (Соколов В)")
class ModelSearchTest {

    private ModelSearch modelSearch;
    private List<CarModel> catalog;

    @BeforeEach
    void setUp() {
        modelSearch = new ModelSearch();
        catalog = List.of(
            new CarModel("Lamborghini", "Diablo", 4.6, 12),
            new CarModel("Ferrari", "F40", 4.8, 15),
            new CarModel("Audi", "A6", 4.2, 8),
            new CarModel("Aston Martin", "DB5", 4.8, 10)
        );
    }

    @ParameterizedTest(name = "BL-60: пошук за префіксом \"{0}\" повертає {1} моделей")
    @CsvSource({
        "lam, 1",
        "DIA, 1",
        "a, 2",
        "f40, 1",
        "bmw, 0"
    })
    @DisplayName("BL-60: пошук за префіксом марки або моделі без урахування регістру")
    void searchByPrefixIgnoresCase(String query, int expectedCount) {
    List<CarModel> found = modelSearch.search(query, catalog);
    assertEquals(expectedCount, found.size());
}

@ParameterizedTest(name = "BL-60: порожній або пробільний запит повертає порожній список")
@NullAndEmptySource
@ValueSource(strings = {"   ", "\t"})
@DisplayName("BL-60: порожній або пробільний запит повертає порожній список")
void emptyOrBlankQueryReturnsEmptyList(String query) {
    List<CarModel> found = modelSearch.search(query, catalog);
    assertTrue(found.isEmpty(), "Очікувався порожній список для порожнього запиту, отримано: " + found.size());
}

@Test
@DisplayName("BL-60: передача null замість колекції моделей викликає IllegalArgumentException")
void searchNullModelsThrows() {
    assertThrows(IllegalArgumentException.class, () -> modelSearch.search("Audi", null));
}

@Test
@DisplayName("BL-70: при однакових рейтингах моделі впорядковуються за повною назвою за алфавітом")
void sortByRatingTieBreaksAlphabetically() {
    List<CarModel> equalRatingModels = List.of(
        new CarModel("Ferrari", "F40", 4.8, 15),
        new CarModel("Aston Martin", "DB5", 4.8, 10)
    );

    List<CarModel> sorted = modelSearch.sortByRating(equalRatingModels);

    assertAll("Тай-брейк за повною назвою A-Z",
        () -> assertEquals(2, sorted.size()),
        () -> assertEquals("Aston Martin DB5", sorted.get(0).fullName()),
        () -> assertEquals("Ferrari F40", sorted.get(1).fullName())
    );
}

@Test
@DisplayName("BL-70: передача null у sortByRating викликає IllegalArgumentException")
void sortByRatingNullModelsThrows() {
    assertThrows(IllegalArgumentException.class, () -> modelSearch.sortByRating(null));
}
}