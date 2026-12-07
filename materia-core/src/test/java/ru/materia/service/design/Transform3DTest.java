
package ru.materia.service.design;

import org.junit.jupiter.api.Test;
import ru.materia.model.design.Transform3D;

import static org.junit.jupiter.api.Assertions.*;

public class Transform3DTest {

    @Test
    void shouldStoreCoordinatesAndRotations() {
        Transform3D transform = new Transform3D(100, 200, -50, 0, 90, 180);

        assertAll(
                () -> assertEquals(100, transform.getX()),
                () -> assertEquals(200, transform.getY()),
                () -> assertEquals(-50, transform.getZ()),
                () -> assertEquals(0, transform.getRotationX()),
                () -> assertEquals(90, transform.getRotationY()),
                () -> assertEquals(180, transform.getRotationZ())
        );
    }

    @Test
    void shouldAcceptZeroCoordinates() {
        Transform3D transform = new Transform3D(0, 0, 0, 0, 0, 0);

        assertEquals(0, transform.getX());
        assertEquals(0, transform.getY());
        assertEquals(0, transform.getRotationZ());
    }

    @Test
    void shouldRejectInvalidNumbers() {
        double[] invalidNumbers = {
                Double.NaN,
                Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY
        };

        for (double invalid : invalidNumbers) {
            for (int i = 0; i < 6; i++) {
                double[] values = {0, 0, 0, 0, 0, 0};
                values[i] = invalid;

                assertThrows(IllegalArgumentException.class,
                        () -> new Transform3D(values[0], values[1], values[2],
                                values[3], values[4], values[5]));
            }
        }
    }
}
