import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
public class Vector3DTest {
    private final double DELTA = 0.0001;
    @Test
    public void testAdd() {
        Vector3D a = new Vector3D(2, 3, 4);
        Vector3D b = new Vector3D(5, 1, 2);
        Vector3D result = (Vector3D) a.add(b);
        assertEquals(7, result.getX(), DELTA);
        assertEquals(4, result.getY(), DELTA);
        assertEquals(6, result.getZ(), DELTA);
    }
    @Test
    public void testSub() {
        Vector3D a = new Vector3D(2, 3, 4);
        Vector3D b = new Vector3D(5, 1, 2);
        Vector3D result = (Vector3D) a.sub(b);
        assertEquals(-3, result.getX(), DELTA);
        assertEquals(2, result.getY(), DELTA);
        assertEquals(2, result.getZ(), DELTA);
    }
    @Test
    public void testMultiply() {
        Vector3D a = new Vector3D(2, 3, 4);
        Vector3D result = (Vector3D) a.multiply(2);
        assertEquals(4, result.getX(), DELTA);
        assertEquals(6, result.getY(), DELTA);
        assertEquals(8, result.getZ(), DELTA);
    }
    @Test
    public void testScalar() {
        Vector3D a = new Vector3D(2, 3, 4);
        Vector3D b = new Vector3D(5, 1, 2);
        assertEquals(21, a.scalar(b), DELTA);
    }
    @Test
    public void testLen() {
        Vector3D a = new Vector3D(2, 3, 4);
        assertEquals(5.3851, a.len(), DELTA);
    }
    @Test
    public void testAddDifferentDimensions() {
        Vector3D a = new Vector3D(1, 2, 3);
        Vector2D b = new Vector2D(1, 2);
        assertThrows(IllegalArgumentException.class, () -> a.add(b));
    }
    @Test
    public void testSubDifferentDimensions() {
        Vector3D a = new Vector3D(1, 2, 3);
        Vector2D b = new Vector2D(1, 2);
        assertThrows(IllegalArgumentException.class, () -> a.sub(b));
    }
    @Test
    public void testScalarDifferentDimensions() {
        Vector3D a = new Vector3D(1, 2, 3);
        Vector2D b = new Vector2D(1, 2);
        assertThrows(IllegalArgumentException.class, () -> a.scalar(b));
    }
}