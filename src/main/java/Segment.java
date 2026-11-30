public class Segment {
    private final Vector start;
    private final Vector end;
    public Segment(Vector start, Vector end) {
        this.start = start;
        this.end = end;
    }
    public Vector getStart() { return start; }
    public Vector getEnd() { return end; }
    public double len() {
        return end.sub(start).len();
    }
    public double distanceTo(Vector point) {
        Vector s = point.sub(start);
        Vector u = end.sub(start);
        Vector q = point.sub(end);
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