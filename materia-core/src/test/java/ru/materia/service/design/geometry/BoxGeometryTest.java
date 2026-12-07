
package ru.materia.service.design.geometry;

import org.junit.jupiter.api.Test;
import ru.materia.model.design.geometry.BoxGeometry;

import static org.junit.jupiter.api.Assertions.*;

public class BoxGeometryTest {

    @Test
    void shouldCalculateVolume() {
        BoxGeometry geometry = new BoxGeometry(1200, 25, 600);

        assertEquals(18_000_000, geometry.volumeMm3());
    }

    @Test
    void shouldCalculateSurfaceArea() {
        BoxGeometry geometry = new BoxGeometry(1200, 25, 600);

        assertEquals(1_530_000, geometry.surfaceAreaMm2());
    }

    @Test
    void shouldStoreDimensions() {
        BoxGeometry geometry = new BoxGeometry(1200, 25, 600);

        assertAll(
                () -> assertEquals(1200, geometry.getWidth()),
                () -> assertEquals(25, geometry.getHeight()),
                () -> assertEquals(600, geometry.getDepth())
        );
    }

    @Test
    void shouldRejectInvalidDimensions() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new BoxGeometry(0, 25, 600)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new BoxGeometry(1200, -25, 600)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new BoxGeometry(1200, 25, Double.NaN)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new BoxGeometry(Double.POSITIVE_INFINITY, 25, 600))
        );
    }
}
