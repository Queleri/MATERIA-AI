
package ru.materia.model.design.geometry;

public class BoxGeometry implements Geometry {

    private final double width;
    private final double height;
    private final double depth;

    public BoxGeometry(double width, double height, double depth) {
        if (!Double.isFinite(width) || !Double.isFinite(height) || !Double.isFinite(depth)
                || width <= 0 || height <= 0 || depth <= 0)
            throw new IllegalArgumentException("Размеры геометрии должны быть положительными числами");

        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    @Override
    public double volumeMm3() {
        return width * height * depth;
    }

    @Override
    public double surfaceAreaMm2() {
        return 2 * (width * height + width * depth + height * depth);
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getDepth() { return depth; }
}
