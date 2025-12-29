
import java.util.Scanner;

/**
 * Simple object-oriented calculator.
 *
 * Inputs: a (double), b (double), operation (String)
 */
public class Program1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter first number (a): ");
		double a = readDouble(sc);

		System.out.print("Enter second number (b): ");
		double b = readDouble(sc);

		System.out.print("Enter operation (add, sub, mul, div): ");
		String op = sc.next().trim();

		Calculator calc = new Calculator(a, b);
		try {
			double result = calc.calculate(op);
			System.out.println("Result: " + result);
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		} finally {
			sc.close();
		}
	}

	private static double readDouble(Scanner sc) {
		while (!sc.hasNextDouble()) {
			System.out.print("Please enter a valid number: ");
			sc.next();
		}
		return sc.nextDouble();
	}
}

/**
 * OOP Calculator class with basic operations.
 */
class Calculator {
	private final double a;
	private final double b;

	public Calculator(double a, double b) {
		this.a = a;
		this.b = b;
	}

	public double add() {
		return a + b;
	}

	public double subtract() {
		return a - b;
	}

	public double multiply() {
		return a * b;
	}

	public double divide() {
		if (b == 0) {
			throw new IllegalArgumentException("Division by zero is not allowed.");
		}
		return a / b;
	}

	/**
	 * Calculate based on operation words: add, sub, mul, div.
	 */
	public double calculate(String op) {
		if (op == null || op.isEmpty()) {
			throw new IllegalArgumentException("Operation is required.");
		}
		String key = op.toLowerCase();
		if (key.equals("add") || key.equals("addition")) {
			return add();
		} else if (key.equals("sub") || key.equals("subtract") || key.equals("subtraction")) {
			return subtract();
		} else if (key.equals("mul") || key.equals("multiply") || key.equals("multiplication")) {
			return multiply();
		} else if (key.equals("div") || key.equals("divide") || key.equals("division")) {
			return divide();
		} else {
			throw new IllegalArgumentException("Unknown operation: " + op + " (use add, sub, mul or div)");
		}
	}
}