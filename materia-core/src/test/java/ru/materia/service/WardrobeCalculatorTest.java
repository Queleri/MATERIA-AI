
package ru.materia.service;

import org.junit.jupiter.api.Test;
import ru.materia.model.FurniturePart;
import ru.materia.model.specification.ProductComponent;
import ru.materia.model.specification.ProductDimensions;
import ru.materia.model.specification.ProductSpecification;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WardrobeCalculatorTest {

    private final WardrobeCalculator calculator = new WardrobeCalculator();

    private final ProductComponent doors = new ProductComponent("Распашная дверь", "Дверь", 2);
    private final ProductComponent shelves = new ProductComponent("Внутренняя полка", "Полка", 3);

    private ProductSpecification spec(String name, String type, int width, int height,
                                      int depth, ProductComponent... components) {
        return new ProductSpecification(name, type,
                new ProductDimensions(width, height, depth), List.of(components));
    }

    private FurniturePart findPart(List<FurniturePart> parts, String name) {
        return parts.stream()
                .filter(part -> part.getName().equals(name))
                .findFirst()
                .orElseThrow();
    }

    @Test
    void shouldCalculateWardrobeCorrectly() {
        ProductSpecification specification = spec("Деревянный шкаф", "Шкаф",
                1200, 2000, 600, doors, shelves);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(5, parts.size());

        FurniturePart door = findPart(parts, "Дверь");
        FurniturePart top = findPart(parts, "Верхняя панель");
        FurniturePart bottom = findPart(parts, "Нижняя панель");
        FurniturePart side = findPart(parts, "Боковая стенка");
        FurniturePart shelf = findPart(parts, "Полка");

        assertAll(
                () -> assertEquals(1996, door.getLength()),
                () -> assertEquals(597, door.getWidth()),
                () -> assertEquals(16, door.getThickness()),
                () -> assertEquals(2, door.getQuantity()),

                () -> assertEquals(1168, top.getLength()),
                () -> assertEquals(600, top.getWidth()),
                () -> assertEquals(1, top.getQuantity()),

                () -> assertEquals(1168, bottom.getLength()),
                () -> assertEquals(600, bottom.getWidth()),

                () -> assertEquals(2000, side.getLength()),
                () -> assertEquals(600, side.getWidth()),
                () -> assertEquals(2, side.getQuantity()),

                () -> assertEquals(1168, shelf.getLength()),
                () -> assertEquals(600, shelf.getWidth()),
                () -> assertEquals(3, shelf.getQuantity())
        );

        int totalQuantity = parts.stream().mapToInt(FurniturePart::getQuantity).sum();
        assertEquals(9, totalQuantity);
    }

    @Test
    void shouldAcceptGenericProductType() {
        ProductSpecification specification = spec("Деревянный шкаф", "Мебель",
                1200, 2000, 600, doors, shelves);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(5, parts.size());
        assertEquals(2, findPart(parts, "Дверь").getQuantity());
    }

    @Test
    void shouldCalculateWardrobeWithoutShelves() {
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, doors);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(4, parts.size());
        assertTrue(parts.stream().noneMatch(part -> part.getName().equals("Полка")));
    }

    @Test
    void shouldSumShelfQuantities() {
        ProductComponent first = new ProductComponent("Верхняя полка", "Полка", 2);
        ProductComponent second = new ProductComponent("Нижняя полка", "Полка", 1);

        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, doors, first, second);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(3, findPart(parts, "Полка").getQuantity());
    }

    @Test
    void shouldRejectNullSpecification() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate((ProductSpecification) null));
    }

    @Test
    void shouldRejectUnsupportedProduct() {
        ProductSpecification specification = spec("Письменный стол", "Стол",
                1200, 2000, 600, doors, shelves);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectMissingDoors() {
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, shelves);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectTooManyDoors() {
        ProductComponent manyDoors = new ProductComponent("Двери", "Дверь", 7);
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, manyDoors, shelves);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectTooManyShelves() {
        ProductComponent manyShelves = new ProductComponent("Полки", "Полка", 21);
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, doors, manyShelves);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectInvalidWidth() {
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                300, 2000, 600, doors, shelves);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectUnsupportedComponent() {
        ProductComponent drawer = new ProductComponent("Выдвижной ящик", "Ящик", 2);
        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, doors, shelves, drawer);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRecognizeStandardBodyComponents() {
        ProductComponent sides = new ProductComponent("Боковая стенка", "Панель", 2);
        ProductComponent top = new ProductComponent("Верхняя панель", "Панель", 1);

        ProductSpecification specification = spec("Шкаф", "Шкаф",
                1200, 2000, 600, doors, shelves, sides, top);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(5, parts.size());
        assertEquals(2, findPart(parts, "Боковая стенка").getQuantity());
        assertEquals(1, findPart(parts, "Верхняя панель").getQuantity());
    }
}
