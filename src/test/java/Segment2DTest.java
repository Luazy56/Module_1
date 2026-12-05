import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class Segment2DTest {
    private final double DELTA = 0.0001;
    @Test
    public void testLen2D() {
        Vector2D start = new Vector2D(0, 0);
        Vector2D end = new Vector2D(3, 4);
        Segment seg = new Segment(start, end);
        assertEquals(5.0, seg.len(), DELTA);
    }
    @Test
    public void testDistanceToPoint2D() {
        Vector2D start = new Vector2D(0, 0);
        Vector2D end = new Vector2D(10, 0);
        Segment seg = new Segment(start, end);
        Vector2D point1 = new Vector2D(5, 5);
        assertEquals(5.0, seg.distanceTo(point1), DELTA);
        Vector2D point2 = new Vector2D(15, 0);
        assertEquals(5.0, seg.distanceTo(point2), DELTA);
    }
    @Test
    public void testAddDifferentDimensions2D() {
        Vector2D a = new Vector2D(1, 2);
        Vector3D b = new Vector3D(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () -> a.add(b));
    }
    @Test
    public void testSubDifferentDimensions2D() {
        Vector2D a = new Vector2D(1, 2);
        Vector3D b = new Vector3D(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () -> a.sub(b));
    }
}