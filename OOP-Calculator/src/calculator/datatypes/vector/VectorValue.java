package calculator.datatypes.vector;

import calculator.AbstractValue;
import calculator.DivisionByZeroException;
import calculator.OperationNotSupportedException;

/**
 * Класс для работы с векторами произвольной размерности вида (x1, x2, ..., xn).
 */
public class VectorValue extends AbstractValue {
    private final double[] components;

    /**
     * Создает вектор из массива координат.
     * @param components координаты вектора
     */
    public VectorValue(double[] components) {
        this.components = components.clone();
    }

    public int dimension() {
        return components.length;
    }

    public double getComponent(int index) {
        return components[index];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < components.length; i++) {
            sb.append(components[i]);
            if (i < components.length - 1) {
                sb.append(", ");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public AbstractValue add(AbstractValue operand) throws OperationNotSupportedException {
        if (!(operand instanceof VectorValue)) {
            throw new OperationNotSupportedException("+");
        }
        VectorValue other = (VectorValue) operand;
        if (this.dimension() != other.dimension()) {
            throw new OperationNotSupportedException("+ (разные размерности векторов)");
        }
        double[] res = new double[this.dimension()];
        for (int i = 0; i < res.length; i++) {
            res[i] = this.components[i] + other.components[i];
        }
        return new VectorValue(res);
    }

    @Override
    public AbstractValue sub(AbstractValue operand) throws OperationNotSupportedException {
        if (!(operand instanceof VectorValue)) {
            throw new OperationNotSupportedException("-");
        }
        VectorValue other = (VectorValue) operand;
        if (this.dimension() != other.dimension()) {
            throw new OperationNotSupportedException("- (разные размерности векторов)");
        }
        double[] res = new double[this.dimension()];
        for (int i = 0; i < res.length; i++) {
            res[i] = this.components[i] - other.components[i];
        }
        return new VectorValue(res);
    }

    @Override
    public AbstractValue mul(AbstractValue operand) throws OperationNotSupportedException {
        throw new OperationNotSupportedException("*");
    }

    @Override
    public AbstractValue div(AbstractValue operand)
            throws DivisionByZeroException, OperationNotSupportedException {
        throw new OperationNotSupportedException("/");
    }
}
