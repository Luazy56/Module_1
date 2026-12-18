package calculator;

/**
 * Основной класс калькулятора, выполняющий разбор операндов и вычисление результата.
 */
public class Calculator {
	private final AbstractValueParser valueParser;

	public Calculator(AbstractValueParser valueParser) {
		this.valueParser = valueParser;
	}

	/**
	 * Вычисляет результат бинарной операции над строковыми представлениями операндов.
	 *
	 * @param arg1      первый операнд
	 * @param operation знак операции (+, -, *, /)
	 * @param arg2      второй операнд
	 * @return строковое представление результата
	 * @throws ParseValueException            если формат ввода некорректен
	 * @throws DivisionByZeroException        при делении на ноль
	 * @throws OperationNotSupportedException если операция не поддерживается для данных типов
	 */
	public String calculate(String arg1, String operation, String arg2)
			throws DivisionByZeroException, ParseValueException, OperationNotSupportedException {
		AbstractValue left = valueParser.parse(arg1);
		AbstractValue right = valueParser.parse(arg2);
		return MixedOperations.calculate(left, operation, right).toString();
	}
}