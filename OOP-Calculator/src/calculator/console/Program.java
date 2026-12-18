package calculator.console;

import java.util.Scanner;

import calculator.AbstractValueParser;
import calculator.Calculator;
import calculator.UniversalValueParser;
import calculator.datatypes.complex.ComplexValueParser;
import calculator.datatypes.integer.IntegerValueParser;
import calculator.datatypes.rational.RationalValueParser;
import calculator.datatypes.real.RealValueParser;
import calculator.datatypes.vector.VectorValueParser;

/**
 * Консольный интерфейс калькулятора.
 */
public class Program {

	private final Scanner scanner;
	private final Calculator calc;
	private final AbstractValueParser[] valueParsers;

	public Program() {
		scanner = new Scanner(System.in);
		valueParsers = new AbstractValueParser[]{
				new UniversalValueParser(),
				new IntegerValueParser(),
				new RealValueParser(),
				new RationalValueParser(),
				new ComplexValueParser(),
				new VectorValueParser()
		};
		AbstractValueParser parser = inputValueParser();
		System.out.println("Работаем с типом '" + parser.getDatatypeName() + "'");
		System.out.println("Формат ввода: <операнд1> <операция (+, -, *, /)> <операнд2> (без пробелов внутри вектора, например: (1,2,3) * 2)");
		System.out.println("Для выхода введите: exit");
		calc = new Calculator(parser);
	}

	private AbstractValueParser inputValueParser() {
		showChoises();
		if (!scanner.hasNextInt()) {
			scanner.next();
			System.out.println("Ошибка: введите номер режима от 1 до " + valueParsers.length);
			return inputValueParser();
		}
		int choise = scanner.nextInt();
		if (choise >= 1 && choise <= valueParsers.length) {
			return valueParsers[choise - 1];
		} else {
			System.out.println("Неверный выбор!");
			return inputValueParser();
		}
	}

	private void showChoises() {
		System.out.println("Вам нужно выбрать режим работы. Возможные варианты:");
		for (int i = 0; i < valueParsers.length; i++) {
			System.out.println("  " + (i + 1) + ". " + valueParsers[i].getDatatypeName());
		}
	}

	public static void main(String[] args) {
		try {
			Program instance = new Program();
			instance.run();
		} catch (Exception e) {
			e.printStackTrace(System.out);
		}
	}

	private void run() {
		while (true) {
			System.out.print("> ");
			String arg1 = scanner.next();
			if (arg1.equalsIgnoreCase("exit")) {
				System.out.println("Работа калькулятора завершена.");
				break;
			}
			String op = scanner.next();
			String arg2 = scanner.next();
			try {
				System.out.println(" = " + calc.calculate(arg1, op, arg2));
			} catch (Exception exception) {
				System.out.println("Ошибка: " + exception.getLocalizedMessage());
			}
		}
	}
}