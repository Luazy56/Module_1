public class Segment {
    private final Vector3D start;
    private final Vector3D end;
    public Segment(Vector3D start, Vector3D end) {
        this.start = start;
        this.end = end;
    }
    public Vector3D getStart() { return start; }
    public Vector3D getEnd() { return end; }
    public double len() {
        return end.sub(start).len();
    }
    public double distanceTo(Vector3D point) {
        Vector3D s = point.sub(start);
        Vector3D u = end.sub(start);
        Vector3D q = point.sub(end);
        double distS = s.len();
        double distQ = q.len();
        double uDotU = u.scalar(u);
        double sDotU = s.scalar(u);
        double sDotS = s.scalar(s);
        if (sDotU < 0) {
            return distS;
        } else if (sDotU > uDotU) {
            return distQ;
        } else {
            double distLine = Math.sqrt(sDotS - (sDotU * sDotU) / uDotU);
            return distLine;
        }
    }
}