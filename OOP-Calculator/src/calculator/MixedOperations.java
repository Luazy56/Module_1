package calculator;

import calculator.datatypes.complex.ComplexValue;
import calculator.datatypes.integer.IntegerValue;
import calculator.datatypes.rational.RationalValue;
import calculator.datatypes.real.RealValue;
import calculator.datatypes.vector.VectorValue;

/**
 * ¬ыполн€ет арифметические операции между значени€ми одного или разных типов,
 * если данна€ комбинаци€ допустима с точки зрени€ математики.
 */
public class MixedOperations {

    /**
     * ¬ычисл€ет результат операции над двум€ значени€ми с учетом их типов.
     *
     * @param left      левый операнд
     * @param operation знак операции (+, -, *, /)
     * @param right     правый операнд
     * @return результат вычислени€
     * @throws DivisionByZeroException        при делении на ноль
     * @throws OperationNotSupportedException если комбинаци€ типов или операци€ невозможна математически
     */
    public static AbstractValue calculate(AbstractValue left, String operation, AbstractValue right)
            throws DivisionByZeroException, OperationNotSupportedException {

        // 1. ќдинаковые типы обрабатываютс€ напр€мую
        if (left.getClass() == right.getClass()) {
            return applyOperation(left, operation, right);
        }

        // 2. ќперации с векторами (вектор * скал€р, скал€р * вектор, вектор / скал€р)
        if (left instanceof VectorValue || right instanceof VectorValue) {
            return handleVectorCombination(left, operation, right);
        }

        // 3. ќперации между числовыми типами: Integer -> Rational -> Real -> Complex
        if (left instanceof ComplexValue || right instanceof ComplexValue) {
            ComplexValue c1 = toComplex(left);
            ComplexValue c2 = toComplex(right);
            return applyOperation(c1, operation, c2);
        }

        if (left instanceof RealValue || right instanceof RealValue) {
            RealValue r1 = toReal(left);
            RealValue r2 = toReal(right);
            return applyOperation(r1, operation, r2);
        }

        if (left instanceof RationalValue || right instanceof RationalValue) {
            RationalValue q1 = toRational(left);
            RationalValue q2 = toRational(right);
            return applyOperation(q1, operation, q2);
        }

        throw new OperationNotSupportedException(operation);
    }

    private static AbstractValue applyOperation(AbstractValue a, String op, AbstractValue b)
            throws DivisionByZeroException, OperationNotSupportedException {
        switch (op) {
            case "+":
                return a.add(b);
            case "-":
                return a.sub(b);
            case "*":
                return a.mul(b);
            case "/":
                return a.div(b);
            default:
                throw new OperationNotSupportedException(op);
        }
    }

    private static AbstractValue handleVectorCombination(AbstractValue left, String op, AbstractValue right)
            throws DivisionByZeroException, OperationNotSupportedException {
        if (op.equals("+") || op.equals("-")) {
            throw new OperationNotSupportedException(op + " (нельз€ складывать/вычитать вектор и число)");
        }

        if (left instanceof VectorValue && isRealScalar(right)) {
            VectorValue vec = (VectorValue) left;
            double scalar = toDoubleScalar(right);
            if (op.equals("*")) {
                return scaleVector(vec, scalar);
            }
            if (op.equals("/")) {
                if (scalar == 0.0) {
                    throw new DivisionByZeroException();
                }
                return scaleVector(vec, 1.0 / scalar);
            }
        }

        if (isRealScalar(left) && right instanceof VectorValue && op.equals("*")) {
            return scaleVector((VectorValue) right, toDoubleScalar(left));
        }

        throw new OperationNotSupportedException(op + " (недопустима€ операци€ дл€ вектора)");
    }

    private static VectorValue scaleVector(VectorValue vec, double scalar) {
        double[] res = new double[vec.dimension()];
        for (int i = 0; i < res.length; i++) {
            res[i] = vec.getComponent(i) * scalar;
        }
        return new VectorValue(res);
    }

    private static boolean isRealScalar(AbstractValue v) {
        return v instanceof IntegerValue || v instanceof RationalValue || v instanceof RealValue;
    }

    private static double toDoubleScalar(AbstractValue v) {
        if (v instanceof IntegerValue) {
            return Integer.parseInt(v.toString());
        }
        if (v instanceof RationalValue) {
            RationalValue r = (RationalValue) v;
            return (double) r.getNumerator() / r.getDenominator();
        }
        if (v instanceof RealValue) {
            return Double.parseDouble(v.toString());
        }
        throw new IllegalArgumentException("Ќе €вл€етс€ вещественным скал€ром");
    }

    private static RationalValue toRational(AbstractValue v) {
        if (v instanceof RationalValue) {
            return (RationalValue) v;
        }
        if (v instanceof IntegerValue) {
            try {
                return new RationalValue(Integer.parseInt(v.toString()), 1);
            } catch (DivisionByZeroException e) {
                throw new RuntimeException(e);
            }
        }
        throw new IllegalArgumentException("Ќевозможно привести к рациональному числу");
    }

    private static RealValue toReal(AbstractValue v) {
        return new RealValue(toDoubleScalar(v));
    }

    private static ComplexValue toComplex(AbstractValue v) {
        if (v instanceof ComplexValue) {
            return (ComplexValue) v;
        }
        return new ComplexValue(toDoubleScalar(v), 0.0);
    }
}