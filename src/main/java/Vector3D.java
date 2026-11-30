public class Vector3D {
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
    public double scalar(Vector3D v) {
        return (this.x * v.x) + (this.y * v.y) + (this.z * v.z);
    }
    public double len() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
    }
    public Vector3D multiply(double factor) {
        return new Vector3D(this.x * factor, this.y * factor, this.z * factor);
    }
    public Vector3D add(Vector3D v) {
        return new Vector3D(this.x + v.x, this.y + v.y, this.z + v.z);
    }
    public Vector3D sub(Vector3D v) {
        return new Vector3D(this.x - v.x, this.y - v.y, this.z - v.z);
    }
}