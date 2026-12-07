
package ru.materia.model.design;

import java.util.Objects;

public class PartInstance {

    private final String id;
    private final String definitionId;
    private final Transform3D transform;

    public PartInstance(String id, String definitionId, Transform3D transform) {
        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID экземпляра не может быть пустым");

        if (definitionId == null || definitionId.isBlank())
            throw new IllegalArgumentException("ID определения детали не может быть пустым");

        this.id = id;
        this.definitionId = definitionId;
        this.transform = Objects.requireNonNull(transform, "Положение детали не может быть null");
    }

    public String getId() { return id; }
    public String getDefinitionId() { return definitionId; }
    public Transform3D getTransform() { return transform; }
}
