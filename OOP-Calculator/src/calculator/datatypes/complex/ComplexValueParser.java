package calculator.datatypes.complex;

import calculator.AbstractValue;
import calculator.AbstractValueParser;
import calculator.ParseValueException;

/**
 * Парсер для комплексных чисел (форматы: "a+bi", "a-bi", "bi", "a").
 */
public class ComplexValueParser implements AbstractValueParser {

    @Override
    public AbstractValue parse(String value) throws ParseValueException {
        try {
            String s = value.replace(" ", "");
            if (!s.endsWith("i")) {
                // Только действительная часть, например "5" или "-3.5"
                double re = Double.parseDouble(s);
                return new ComplexValue(re, 0);
            }

            // Убираем 'i' в конце
            String withoutI = s.substring(0, s.length() - 1);

            // Ищем последний знак '+' или '-' (не на самой первой позиции)
            int signPos = -1;
            for (int i = 1; i < withoutI.length(); i++) {
                char c = withoutI.charAt(i);
                if (c == '+' || c == '-') {
                    signPos = i;
                }
            }

            if (signPos == -1) {
                // Только мнимая часть, например "3i", "-3i", "i", "-i"
                double im = parseImaginaryPart(withoutI);
                return new ComplexValue(0, im);
            }

            String rePart = withoutI.substring(0, signPos);
            String imPart = withoutI.substring(signPos);

            double re = Double.parseDouble(rePart);
            double im = parseImaginaryPart(imPart);
            return new ComplexValue(re, im);

        } catch (Exception e) {
            throw new ParseValueException("Ожидается формат a+bi или a-bi");
        }
    }

    private double parseImaginaryPart(String s) {
        if (s.equals("") || s.equals("+")) return 1.0;
        if (s.equals("-")) return -1.0;
        return Double.parseDouble(s);
    }

    @Override
    public String getDatatypeName() {
        return "комплексные числа";
    }
}
