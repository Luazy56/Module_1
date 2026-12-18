import calculator.Calculator;
import calculator.DivisionByZeroException;
import calculator.OperationNotSupportedException;
import calculator.ParseValueException;
import calculator.UniversalValueParser;
import calculator.datatypes.complex.ComplexValue;
import calculator.datatypes.complex.ComplexValueParser;
import calculator.datatypes.rational.RationalValue;
import calculator.datatypes.rational.RationalValueParser;
import calculator.datatypes.vector.VectorValue;
import calculator.datatypes.vector.VectorValueParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ћодульные тесты дл€ проверки всех типов данных и их математических комбинаций.
 */
public class DatatypesTest {

    @Test
    public void testRationalOperations() throws Exception {
        RationalValueParser parser = new RationalValueParser();
        RationalValue r1 = (RationalValue) parser.parse("1/2");
        RationalValue r2 = (RationalValue) parser.parse("1/3");

        assertEquals("5/6", r1.add(r2).toString());
        assertEquals("1/6", r1.sub(r2).toString());
        assertEquals("1/6", r1.mul(r2).toString());
        assertEquals("3/2", r1.div(r2).toString());
        assertThrows(DivisionByZeroException.class, () -> new RationalValue(1, 0));
    }

    @Test
    public void testComplexOperations() throws Exception {
        ComplexValueParser parser = new ComplexValueParser();
        ComplexValue c1 = (ComplexValue) parser.parse("2+3i");
        ComplexValue c2 = (ComplexValue) parser.parse("1-2i");

        assertEquals("3.0+1.0i", c1.add(c2).toString());
        assertEquals("1.0+5.0i", c1.sub(c2).toString());
        assertEquals("8.0-1.0i", c1.mul(c2).toString());
        assertThrows(DivisionByZeroException.class, () -> c1.div(new ComplexValue(0, 0)));
    }

    @Test
    public void testVectorOperations() throws Exception {
        VectorValueParser parser = new VectorValueParser();
        VectorValue v1 = (VectorValue) parser.parse("(1,2,3)");
        VectorValue v2 = (VectorValue) parser.parse("(4,5,6)");
        VectorValue vDiffDim = (VectorValue) parser.parse("(1,2)");

        assertEquals("(5.0, 7.0, 9.0)", v1.add(v2).toString());
        assertEquals("(-3.0, -3.0, -3.0)", v1.sub(v2).toString());
        assertThrows(OperationNotSupportedException.class, () -> v1.mul(v2));
        assertThrows(OperationNotSupportedException.class, () -> v1.div(v2));
        assertThrows(OperationNotSupportedException.class, () -> v1.add(vDiffDim));
    }

    @Test
    public void testMixedNumberCombinations() throws Exception {
        Calculator calc = new Calculator(new UniversalValueParser());

        // Integer + Rational -> Rational
        assertEquals("7/3", calc.calculate("2", "+", "1/3"));
        // Rational + Real -> Real
        assertEquals("1.0", calc.calculate("1/2", "+", "0.5"));
        // Integer + Complex -> Complex
        assertEquals("5.0+4.0i", calc.calculate("2", "+", "3+4i"));
        // Rational * Complex -> Complex
        assertEquals("2.0+1.0i", calc.calculate("1/2", "*", "4+2i"));
    }

    @Test
    public void testMixedVectorCombinations() throws Exception {
        Calculator calc = new Calculator(new UniversalValueParser());

        // Vector * Integer scalar
        assertEquals("(2.0, 4.0, 6.0)", calc.calculate("(1,2,3)", "*", "2"));
        // Rational scalar * Vector
        assertEquals("(1.0, 2.0, 3.0)", calc.calculate("1/2", "*", "(2,4,6)"));
        // Vector / Real scalar
        assertEquals("(2.0, 4.0)", calc.calculate("(5,10)", "/", "2.5"));

        // Invalid mathematical combinations
        assertThrows(OperationNotSupportedException.class, () -> calc.calculate("(1,2,3)", "+", "5"));
        assertThrows(OperationNotSupportedException.class, () -> calc.calculate("2", "/", "(1,2,3)"));
        assertThrows(OperationNotSupportedException.class, () -> calc.calculate("(1,2,3)", "*", "2+3i"));
        assertThrows(DivisionByZeroException.class, () -> calc.calculate("(1,2,3)", "/", "0"));
        assertThrows(ParseValueException.class, () -> calc.calculate("abc", "+", "2"));
    }
}