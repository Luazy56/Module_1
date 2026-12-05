import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class SegmentTest {
    private final double DELTA = 0.0001;
    @Test
    public void testLen() {
        // Segment from (0,0,0) to (3,4,0)
        Vector3D start = new Vector3D(0, 0, 0);
        Vector3D end = new Vector3D(3, 4, 0);
        Segment seg = new Segment(start, end);
        assertEquals(5.0, seg.len(), DELTA);
    }
    @Test
    public void testDistanceToPoint() {
        Vector3D start = new Vector3D(0, 0, 0);
        Vector3D end = new Vector3D(10, 0, 0);
        Segment seg = new Segment(start, end);
        Vector3D point1 = new Vector3D(5, 5, 0);
        assertEquals(5.0, seg.distanceTo(point1), DELTA);
        Vector3D point2 = new Vector3D(15, 0, 0);
        assertEquals(5.0, seg.distanceTo(point2), DELTA);
        Vector3D point3 = new Vector3D(-5, 0, 0);
        assertEquals(5.0, seg.distanceTo(point3), DELTA);
    }
    @Test
    public void testDifferentDimensions() {
        Vector3D start3D = new Vector3D(0, 0, 0);
        Vector2D end2D = new Vector2D(1, 1);
        assertThrows(IllegalArgumentException.class, () -> new Segment(start3D, end2D));
    }
    @Test
    public void testZeroLengthSegment() {
        Vector3D point = new Vector3D(5, 5, 5);
        Segment zeroSeg = new Segment(point, point); // Start and end are the same
        Vector3D testPoint = new Vector3D(5, 10, 5);
        assertEquals(5.0, zeroSeg.distanceTo(testPoint), DELTA);
    }
}