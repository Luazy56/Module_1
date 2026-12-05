/**
 * Класс, представляющий отрезок в пространстве любой размерности.
 */
public class Segment {
    private final Vector start;
    private final Vector end;
    /**
     * Создает новый отрезок.
     * @param start начальная точка отрезка.
     * @param end конечная точка отрезка.
     * @throws IllegalArgumentException если размерности начальной и конечной точек не совпадают.
     */
    public Segment(Vector start, Vector end) {
        if (start.dimension() != end.dimension()) {
            throw new IllegalArgumentException("Начало и конец отрезка должны иметь одинаковую размерность");
        }
        this.start = start;
        this.end = end;
    }
    public Vector getStart() { return start; }
    public Vector getEnd() { return end; }
    /**
     * Вычисляет длину отрезка.
     * @return длина отрезка.
     */
    public double len() {
        return end.sub(start).len();
    }
    /**
     * Вычисляет минимальное расстояние от заданной точки до данного отрезка.
     * Логика расчета: вычисляются векторы s (от начала до точки) и u (вектор самого отрезка).
     * Если отрезок нулевой длины (u = 0), возвращается расстояние до начала.
     * Если проекция точки лежит за пределами отрезка, возвращается расстояние до ближайшего конца.
     * Иначе вычисляется перпендикулярное расстояние от точки до прямой, содержащей отрезок.
     * @param point точка, расстояние до которой нужно найти.
     * @return минимальное расстояние от точки до отрезка.
     */
    public double distanceTo(Vector point) {
        Vector s = point.sub(start);
        Vector u = end.sub(start);
        Vector q = point.sub(end);
        double distS = s.len();
        double distQ = q.len();
        double uDotU = u.scalar(u);
        double sDotU = s.scalar(u);
        double sDotS = s.scalar(s);
        // Если вектор u нулевой длины, то отрезок — это точка
        if (uDotU == 0) {
            return distS;
        }
        if (sDotU < 0) {
            return distS; // Точка позади начала
        } else if (sDotU > uDotU) {
            return distQ; // Точка за концом
        } else {
            // Перпендикулярное расстояние до прямой
            double distLine = Math.sqrt(sDotS - (sDotU * sDotU) / uDotU);
            return distLine;
        }
    }
}