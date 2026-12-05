public class Vector2D implements Vector {
    private final double x;
    private final double y;
    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public int dimension() {
        return 2;
    }
    @Override
    public double getComponent(int i) {
        if (i == 0) return x;
        if (i == 1) return y;
        return 0;
    }
    @Override
    public double scalar(Vector v) {
        if (v.dimension() != 2) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return (this.x * v.getComponent(0)) + (this.y * v.getComponent(1));
    }
    @Override
    public double len() {
        return Math.sqrt(this.x * this.x + this.y * this.y);
    }
    @Override
    public Vector multiply(double factor) {
        return new Vector2D(this.x * factor, this.y * factor);
    }
    @Override
    public Vector add(Vector v) {
        if (v.dimension() != 2) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return new Vector2D(this.x + v.getComponent(0), this.y + v.getComponent(1));
    }
    @Override
    public Vector sub(Vector v) {
        if (v.dimension() != 2) {
            throw new IllegalArgumentException("Размерности векторов должны совпадать");
        }
        return new Vector2D(this.x - v.getComponent(0), this.y - v.getComponent(1));
    }
}