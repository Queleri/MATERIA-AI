
package ru.materia.service.design;

import org.junit.jupiter.api.Test;
import ru.materia.model.design.PartDefinition;
import ru.materia.model.design.geometry.BoxGeometry;
import ru.materia.model.design.geometry.Geometry;

import static org.junit.jupiter.api.Assertions.*;

public class PartDefinitionTest {

    private final Geometry geometry = new BoxGeometry(500, 20, 300);

    @Test
    void shouldCreatePartDefinition() {
        PartDefinition part = new PartDefinition("part-1", "Полка", geometry, "wood-1");

        assertAll(
                () -> assertEquals("part-1", part.getId()),
                () -> assertEquals("Полка", part.getName()),
                () -> assertSame(geometry, part.getGeometry()),
                () -> assertEquals("wood-1", part.getMaterialId())
        );
    }

    @Test
    void shouldAllowUndefinedMaterial() {
        PartDefinition part = new PartDefinition("part-1", "Полка", geometry, null);

        assertNull(part.getMaterialId());
    }

    @Test
    void shouldRejectInvalidId() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartDefinition(null, "Полка", geometry, null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartDefinition(" ", "Полка", geometry, null))
        );
    }

    @Test
    void shouldRejectInvalidName() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartDefinition("part-1", null, geometry, null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartDefinition("part-1", "", geometry, null))
        );
    }

    @Test
    void shouldRejectNullGeometry() {
        assertThrows(NullPointerException.class,
                () -> new PartDefinition("part-1", "Полка", null, null));
    }

    @Test
    void shouldRejectBlankMaterialId() {
        assertThrows(IllegalArgumentException.class,
                () -> new PartDefinition("part-1", "Полка", geometry, "  "));
    }
}
