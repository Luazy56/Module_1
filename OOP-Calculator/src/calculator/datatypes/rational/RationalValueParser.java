package calculator.datatypes.rational;

import calculator.AbstractValue;
import calculator.AbstractValueParser;
import calculator.DivisionByZeroException;
import calculator.ParseValueException;

/**
 * Парсер для рациональных чисел (формат "a/b" или целое число "a").
 */
public class RationalValueParser implements AbstractValueParser {

    @Override
    public AbstractValue parse(String value) throws ParseValueException {
        try {
            if (value.contains("/")) {
                String[] parts = value.split("/");
                if (parts.length != 2) {
                    throw new ParseValueException("Ожидается формат числитель/знаменатель");
                }
                int num = Integer.parseInt(parts[0].trim());
                int den = Integer.parseInt(parts[1].trim());
                return new RationalValue(num, den);
            } else {
                int num = Integer.parseInt(value.trim());
                return new RationalValue(num, 1);
            }
        } catch (NumberFormatException | DivisionByZeroException e) {
            throw new ParseValueException(e.getMessage());
        }
    }

    @Override
    public String getDatatypeName() {
        return "рациональные числа";
    }
}
