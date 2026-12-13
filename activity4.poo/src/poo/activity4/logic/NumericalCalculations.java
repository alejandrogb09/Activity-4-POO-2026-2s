package poo.activity4.logic;

import java.util.InputMismatchException;
import java.util.Scanner;

public class NumericalCalculations {

    public static void calculateNaturalLogarithm(double value) {
        try {
            if (value <= 0) {
                throw new ArithmeticException("Value must be a positive number.");
            }
            double result = Math.log(value);
            System.out.println("Natural logarithm result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Value must be a positive number to calculate the natural logarithm.");
        } catch (InputMismatchException e) {
            System.out.println("Value must be numeric to calculate the natural logarithm.");
        }
    }

    public static void calculateSquareRoot(double value) {
        try {
            if (value <= 0) {
                throw new ArithmeticException("Value must be a positive number.");
            }
            double result = Math.sqrt(value);
            System.out.println("Square root result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Value must be a positive number to calculate the square root.");
        } catch (InputMismatchException e) {
            System.out.println("Value must be numeric to calculate the square root.");
        }
    }

    public static String computeNaturalLogarithmResult(double value) {
        try {
            if (value <= 0) {
                throw new ArithmeticException("Value must be a positive number to calculate the natural logarithm.");
            }
            double result = Math.log(value);
            return "Natural logarithm (ln) = " + result;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Value must be a positive number to calculate the natural logarithm.");
        } catch (InputMismatchException e) {
            throw new InputMismatchException("Value must be numeric to calculate the natural logarithm.");
        }
    }

    public static String computeSquareRootResult(double value) {
        try {
            if (value <= 0) {
                throw new ArithmeticException("Value must be a positive number to calculate the square root.");
            }
            double result = Math.sqrt(value);
            return "Square root (sqrt) = " + result;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Value must be a positive number to calculate the square root.");
        } catch (InputMismatchException e) {
            throw new InputMismatchException("Value must be numeric to calculate the square root.");
        }
    }

    public static void main(String[] args) {
        System.out.print("Numeric value = ");
        Scanner scanner = new Scanner(System.in);
        try {
            double value = scanner.nextDouble();
            calculateNaturalLogarithm(value);
            calculateSquareRoot(value);
        } catch (InputMismatchException e) {
            System.out.println("Input must be a valid numeric value.");
        } finally {
            scanner.close();
        }
    }
}