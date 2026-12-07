
package ru.materia.model.design;

import ru.materia.model.design.geometry.Geometry;
import java.util.Objects;

public class PartDefinition {

    private final String id;
    private final String name;
    private final Geometry geometry;
    private final String materialId;

    public PartDefinition(String id, String name, Geometry geometry, String materialId) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID детали не может быть пустым");

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название детали не может быть пустым");

        if (materialId != null && materialId.isBlank())
            throw new IllegalArgumentException("Некорректный ID материала");

        this.id = id;
        this.name = name;
        this.geometry = Objects.requireNonNull(geometry, "Геометрия не может быть null");
        this.materialId = materialId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Geometry getGeometry() { return geometry; }
    public String getMaterialId() { return materialId; }
}
