package calculator.datatypes.vector;

import calculator.AbstractValue;
import calculator.AbstractValueParser;
import calculator.ParseValueException;

/**
 * Парсер для векторов (формат: "(1,2,3)" или "1,2,3").
 */
public class VectorValueParser implements AbstractValueParser {

    @Override
    public AbstractValue parse(String value) throws ParseValueException {
        try {
            String s = value.trim();
            if (s.startsWith("(") && s.endsWith(")")) {
                s = s.substring(1, s.length() - 1);
            }
            if (s.trim().isEmpty()) {
                throw new ParseValueException("Вектор не может быть пустым");
            }
            String[] parts = s.split(",");
            double[] components = new double[parts.length];
            for (int i = 0; i < parts.length; i++) {
                components[i] = Double.parseDouble(parts[i].trim());
            }
            return new VectorValue(components);
        } catch (NumberFormatException e) {
            throw new ParseValueException("Ожидается формат (x1,x2,...)");
        }
    }

    @Override
    public String getDatatypeName() {
        return "векторы";
    }
}
