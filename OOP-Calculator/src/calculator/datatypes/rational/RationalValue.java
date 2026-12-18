package calculator.datatypes.rational;

import calculator.AbstractValue;
import calculator.DivisionByZeroException;

/**
 * Класс для работы с рациональными числами (дробями вида числитель/знаменатель).
 */
public class RationalValue extends AbstractValue {
    private final int numerator;   // числитель
    private final int denominator; // знаменатель

    /**
     * Создает рациональное число и автоматически сокращает дробь.
     * @param numerator числитель
     * @param denominator знаменатель
     * @throws DivisionByZeroException если знаменатель равен 0
     */
    public RationalValue(int numerator, int denominator) throws DivisionByZeroException {
        if (denominator == 0) {
            throw new DivisionByZeroException();
        }
        // Переносим знак минус в числитель
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        // Сокращаем дробь с помощью НОД
        int common = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / common;
        this.denominator = denominator / common;
    }

    // Нахождение наибольшего общего делителя (алгоритм Евклида)
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    @Override
    public String toString() {
        if (denominator == 1) {
            return Integer.toString(numerator);
        }
        return numerator + "/" + denominator;
    }

    @Override
    public AbstractValue add(AbstractValue operand) {
        RationalValue other = (RationalValue) operand;
        int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        try {
            return new RationalValue(newNum, newDen);
        } catch (DivisionByZeroException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AbstractValue sub(AbstractValue operand) {
        RationalValue other = (RationalValue) operand;
        int newNum = this.numerator * other.denominator - other.numerator * this.denominator;
        int newDen = this.denominator * other.denominator;
        try {
            return new RationalValue(newNum, newDen);
        } catch (DivisionByZeroException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AbstractValue mul(AbstractValue operand) {
        RationalValue other = (RationalValue) operand;
        int newNum = this.numerator * other.numerator;
        int newDen = this.denominator * other.denominator;
        try {
            return new RationalValue(newNum, newDen);
        } catch (DivisionByZeroException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AbstractValue div(AbstractValue operand) throws DivisionByZeroException {
        RationalValue other = (RationalValue) operand;
        if (other.numerator == 0) {
            throw new DivisionByZeroException();
        }
        int newNum = this.numerator * other.denominator;
        int newDen = this.denominator * other.numerator;
        return new RationalValue(newNum, newDen);
    }
}
