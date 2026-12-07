
package ru.materia.model.design;

public class Transform3D {

    private final double x;
    private final double y;
    private final double z;
    private final double rotationX;
    private final double rotationY;
    private final double rotationZ;

    public Transform3D(double x, double y, double z,
                       double rotationX, double rotationY, double rotationZ) {

        if (!Double.isFinite(x) || !Double.isFinite(y) || !Double.isFinite(z)
                || !Double.isFinite(rotationX) || !Double.isFinite(rotationY)
                || !Double.isFinite(rotationZ))
            throw new IllegalArgumentException("Некорректные координаты или повороты");

        this.x = x;
        this.y = y;
        this.z = z;
        this.rotationX = rotationX;
        this.rotationY = rotationY;
        this.rotationZ = rotationZ;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public double getRotationX() { return rotationX; }
    public double getRotationY() { return rotationY; }
    public double getRotationZ() { return rotationZ; }
}
