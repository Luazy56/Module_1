package calculator.datatypes.complex;

import calculator.AbstractValue;
import calculator.DivisionByZeroException;

/**
 * Класс для работы с комплексными числами вида a + bi.
 */
public class ComplexValue extends AbstractValue {
    private final double re; // действительная часть (real)
    private final double im; // мнимая часть (imaginary)

    /**
     * Создает комплексное число.
     * @param re действительная часть
     * @param im мнимая часть
     */
    public ComplexValue(double re, double im) {
        this.re = re;
        this.im = im;
    }

    public double getRe() {
        return re;
    }

    public double getIm() {
        return im;
    }

    @Override
    public String toString() {
        if (im == 0) {
            return Double.toString(re);
        }
        if (re == 0) {
            return im + "i";
        }
        if (im < 0) {
            return re + "-" + Math.abs(im) + "i";
        }
        return re + "+" + im + "i";
    }

    @Override
    public AbstractValue add(AbstractValue operand) {
        ComplexValue other = (ComplexValue) operand;
        return new ComplexValue(this.re + other.re, this.im + other.im);
    }

    @Override
    public AbstractValue sub(AbstractValue operand) {
        ComplexValue other = (ComplexValue) operand;
        return new ComplexValue(this.re - other.re, this.im - other.im);
    }

    @Override
    public AbstractValue mul(AbstractValue operand) {
        ComplexValue other = (ComplexValue) operand;
        double newRe = this.re * other.re - this.im * other.im;
        double newIm = this.re * other.im + this.im * other.re;
        return new ComplexValue(newRe, newIm);
    }

    @Override
    public AbstractValue div(AbstractValue operand) throws DivisionByZeroException {
        ComplexValue other = (ComplexValue) operand;
        double denominator = other.re * other.re + other.im * other.im;
        if (denominator == 0.0) {
            throw new DivisionByZeroException();
        }
        double newRe = (this.re * other.re + this.im * other.im) / denominator;
        double newIm = (this.im * other.re - this.re * other.im) / denominator;
        return new ComplexValue(newRe, newIm);
    }
}
