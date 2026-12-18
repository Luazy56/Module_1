package calculator;

import calculator.datatypes.complex.ComplexValueParser;
import calculator.datatypes.integer.IntegerValueParser;
import calculator.datatypes.rational.RationalValueParser;
import calculator.datatypes.real.RealValueParser;
import calculator.datatypes.vector.VectorValueParser;

/**
 * Универсальный парсер, автоматически определяющий тип введенного значения
 * (вектор, комплексное, рациональное, вещественное или целое число).
 */
public class UniversalValueParser implements AbstractValueParser {
    private final VectorValueParser vectorParser = new VectorValueParser();
    private final ComplexValueParser complexParser = new ComplexValueParser();
    private final RationalValueParser rationalParser = new RationalValueParser();
    private final RealValueParser realParser = new RealValueParser();
    private final IntegerValueParser integerParser = new IntegerValueParser();

    @Override
    public AbstractValue parse(String value) throws ParseValueException {
        if (value == null || value.trim().isEmpty()) {
            throw new ParseValueException("Пустой ввод");
        }
        String s = value.trim();

        // 1. Вектор: начинается с '(' или содержит ','
        if ((s.startsWith("(") && s.endsWith(")")) || s.contains(",")) {
            return vectorParser.parse(s);
        }

        // Убираем внешние скобки, если число записано как (2+3i) или (-1/2)
        if (s.startsWith("(") && s.endsWith(")")) {
            s = s.substring(1, s.length() - 1).trim();
        }

        // 2. Комплексное число: содержит 'i'
        if (s.endsWith("i")) {
            return complexParser.parse(s);
        }

        // 3. Рациональное число (дробь): содержит '/'
        if (s.contains("/")) {
            return rationalParser.parse(s);
        }

        // 4. Вещественное число: содержит '.' или экспоненту 'e'/'E'
        if (s.contains(".") || s.toLowerCase().contains("e")) {
            return realParser.parse(s);
        }

        // 5. Целое число
        return integerParser.parse(s);
    }

    @Override
    public String getDatatypeName() {
        return "все типы данных (автоопределение и комбинации)";
    }
}