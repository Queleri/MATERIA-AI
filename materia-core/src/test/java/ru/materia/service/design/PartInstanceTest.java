
package ru.materia.service.design;

import org.junit.jupiter.api.Test;
import ru.materia.model.design.PartInstance;
import ru.materia.model.design.Transform3D;

import static org.junit.jupiter.api.Assertions.*;

public class PartInstanceTest {

    private final Transform3D transform = new Transform3D(100, 200, 300, 0, 0, 90);

    @Test
    void shouldCreatePartInstance() {
        PartInstance instance = new PartInstance("instance-1", "part-1", transform);

        assertAll(
                () -> assertEquals("instance-1", instance.getId()),
                () -> assertEquals("part-1", instance.getDefinitionId()),
                () -> assertSame(transform, instance.getTransform())
        );
    }

    @Test
    void shouldRejectInvalidId() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartInstance(null, "part-1", transform)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartInstance(" ", "part-1", transform))
        );
    }

    @Test
    void shouldRejectInvalidDefinitionId() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartInstance("instance-1", null, transform)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new PartInstance("instance-1", "", transform))
        );
    }

    @Test
    void shouldRejectNullTransform() {
        assertThrows(NullPointerException.class,
                () -> new PartInstance("instance-1", "part-1", null));
    }
}
