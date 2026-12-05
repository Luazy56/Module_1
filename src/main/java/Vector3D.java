public class Vector3D implements Vector {
    private final double x;
    private final double y;
    private final double z;
    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    @Override
    public int dimension() {
        return 3;
    }
    @Override
    public double getComponent(int i) {
        if (i == 0) return x;
        if (i == 1) return y;
        if (i == 2) return z;
        return 0;
    }
    @Override
    public double scalar(Vector v) {
        if (v.dimension() != 3) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return (this.x * v.getComponent(0)) + (this.y * v.getComponent(1)) + (this.z * v.getComponent(2));
    }
    @Override
    public double len() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    @Override
    public Vector multiply(double factor) {
        return new Vector3D(this.x * factor, this.y * factor, this.z * factor);
    }
    @Override
    public Vector add(Vector v) {
        if (v.dimension() != 3) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return new Vector3D(this.x + v.getComponent(0), this.y + v.getComponent(1), this.z + v.getComponent(2));
    }
    @Override
    public Vector sub(Vector v) {
        if (v.dimension() != 3) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return new Vector3D(this.x - v.getComponent(0), this.y - v.getComponent(1), this.z - v.getComponent(2));
    }
}