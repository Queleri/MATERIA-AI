
package ru.materia.service;

import org.junit.jupiter.api.Test;
import ru.materia.model.FurniturePart;
import ru.materia.model.specification.ProductComponent;
import ru.materia.model.specification.ProductDimensions;
import ru.materia.model.specification.ProductSpecification;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeskCalculatorTest {

    private final DeskCalculator calculator = new DeskCalculator();

    private final ProductComponent tabletop = new ProductComponent("Столешница", "Панель", 1);
    private final ProductComponent legs = new ProductComponent("Ножки", "Опора", 4);

    private ProductSpecification spec(String type, int width, int height, int depth,
                                      ProductComponent... components) {
        return new ProductSpecification("Тестовое изделие", type,
                new ProductDimensions(width, height, depth), List.of(components));
    }

    @Test
    void shouldCalculateDeskCorrectly() {
        ProductSpecification specification = spec("Письменный стол", 1200, 750, 600, tabletop, legs);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(2, parts.size());

        FurniturePart top = parts.get(0);
        assertAll(
                () -> assertEquals("Столешница", top.getName()),
                () -> assertEquals(1200, top.getLength()),
                () -> assertEquals(600, top.getWidth()),
                () -> assertEquals(25, top.getThickness()),
                () -> assertEquals(1, top.getQuantity())
        );

        FurniturePart leg = parts.get(1);
        assertAll(
                () -> assertEquals("Ножка", leg.getName()),
                () -> assertEquals(725, leg.getLength()),
                () -> assertEquals(50, leg.getWidth()),
                () -> assertEquals(50, leg.getThickness()),
                () -> assertEquals(4, leg.getQuantity())
        );
    }

    @Test
    void shouldRejectNullSpecification() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(null));
    }

    @Test
    void shouldRejectUnsupportedProduct() {
        ProductSpecification specification = spec("Шкаф", 1200, 750, 600, tabletop, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectInvalidWidth() {
        ProductSpecification specification = spec("Стол", 100, 750, 600, tabletop, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectInvalidDepth() {
        ProductSpecification specification = spec("Стол", 1200, 750, 3001, tabletop, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectInvalidHeight() {
        ProductSpecification specification = spec("Стол", 1200, 25, 600, tabletop, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectMissingTabletop() {
        ProductSpecification specification = spec("Стол", 1200, 750, 600, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectMultipleTabletops() {
        ProductComponent tops = new ProductComponent("Столешница", "Панель", 2);
        ProductSpecification specification = spec("Стол", 1200, 750, 600, tops, legs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectMissingLegs() {
        ProductSpecification specification = spec("Стол", 1200, 750, 600, tabletop);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectTooManyLegs() {
        ProductComponent manyLegs = new ProductComponent("Ножки", "Опора", 101);
        ProductSpecification specification = spec("Стол", 1200, 750, 600, tabletop, manyLegs);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRejectUnsupportedComponent() {
        ProductComponent drawer = new ProductComponent("Выдвижной ящик", "Ящик", 1);
        ProductSpecification specification = spec("Стол", 1200, 750, 600, tabletop, legs, drawer);

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(specification));
    }

    @Test
    void shouldRecognizeAlternativeNames() {
        ProductComponent surface = new ProductComponent("Рабочая поверхность", "Панель", 1);
        ProductComponent supports = new ProductComponent("Опоры", "support", 4);
        ProductSpecification specification = spec("DESK", 1000, 700, 500, surface, supports);

        List<FurniturePart> parts = calculator.calculate(specification);

        assertEquals(2, parts.size());
        assertEquals(1000, parts.get(0).getLength());
        assertEquals(500, parts.get(0).getWidth());
        assertEquals(675, parts.get(1).getLength());
        assertEquals(4, parts.get(1).getQuantity());
    }
}
