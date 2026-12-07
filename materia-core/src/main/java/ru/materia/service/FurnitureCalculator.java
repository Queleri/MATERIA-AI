
package ru.materia.service;

import ru.materia.model.FurniturePart;
import ru.materia.model.specification.ProductSpecification;
import java.util.List;

public interface FurnitureCalculator {

    boolean supports(ProductSpecification specification);

    List<FurniturePart> calculate(ProductSpecification specification);
}
