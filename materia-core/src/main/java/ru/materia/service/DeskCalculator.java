
package ru.materia.service;

import ru.materia.model.FurniturePart;
import ru.materia.model.specification.ProductComponent;
import ru.materia.model.specification.ProductDimensions;
import ru.materia.model.specification.ProductSpecification;

import java.util.List;
import java.util.Locale;

public class DeskCalculator implements FurnitureCalculator{

    private static final int TABLETOP_THICKNESS = 25;
    private static final int LEG_SIZE = 50;

    @Override
    public boolean supports(ProductSpecification specification) {
        if (specification == null)
            return false;

        String type = specification.getProductType() == null ? "" :
                specification.getProductType().toLowerCase(Locale.ROOT);

        String name = specification.getProductName() == null ? "" :
                specification.getProductName().toLowerCase(Locale.ROOT);

        return type.contains("стол") || type.contains("desk") || type.contains("table")
                || name.contains("стол") || name.contains("desk") || name.contains("table");
    }


    public List<FurniturePart> calculate(ProductSpecification specification) {
        if (specification == null)
            throw new IllegalArgumentException("Спецификация стола не может быть null");

        if (!supports(specification))
            throw new IllegalArgumentException("Данный калькулятор поддерживает только столы");

        ProductDimensions dimensions = specification.getDimensions();

        int width = dimensions.getWidth();
        int height = dimensions.getHeight();
        int depth = dimensions.getDepth();

        if (width <= LEG_SIZE * 2 || width > 3000 || depth <= LEG_SIZE * 2 || depth > 3000)
            throw new IllegalArgumentException("Некорректная ширина или глубина стола");

        if (height <= TABLETOP_THICKNESS || height > 3000)
            throw new IllegalArgumentException("Некорректная высота стола");

        int tabletopCount = 0;
        int legCount = 0;

        for (ProductComponent component : specification.getComponents()) {
            String name = component.getName().toLowerCase(Locale.ROOT);
            String type = component.getType().toLowerCase(Locale.ROOT);

            if (name.contains("столешниц") || name.contains("рабочая поверхност") || name.contains("tabletop"))
                tabletopCount += component.getQuantity();

            else if (name.contains("ножк") || name.contains("ног") || name.contains("опор")
                    || name.contains("leg") || type.equals("опора") || type.equals("support"))
                legCount += component.getQuantity();

            else
                throw new IllegalArgumentException("Неподдерживаемый компонент стола: " + component.getName());
        }

        if (tabletopCount != 1)
            throw new IllegalArgumentException("Стол должен содержать одну столешницу");

        if (legCount < 1 || legCount > 100)
            throw new IllegalArgumentException("Некорректное количество ножек");

        FurniturePart tabletop = new FurniturePart(
                "Столешница", width, depth, TABLETOP_THICKNESS, tabletopCount
        );

        FurniturePart legs = new FurniturePart(
                "Ножка", height - TABLETOP_THICKNESS, LEG_SIZE, LEG_SIZE, legCount
        );

        return List.of(tabletop, legs);
    }
}
