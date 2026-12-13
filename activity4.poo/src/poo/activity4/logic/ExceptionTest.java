package poo.activity4.logic;

import java.util.ArrayList;
import java.util.List;

public class ExceptionTest {

    public List<String> runExceptionBlocks() {
        List<String> outputLog = new ArrayList<>();

        try {
            outputLog.add("Entering first try");
            int quotient = 10000 / 0; 
            outputLog.add("After division: " + quotient); 
        } catch (ArithmeticException e) {
            outputLog.add("Division by zero (" + e.getClass().getSimpleName() + ")");
        } finally {
            outputLog.add("Entering first finally");
        }

        try {
            outputLog.add("Entering second try");
            Object obj = null;
            obj.toString();
            outputLog.add("Printing object"); 
        } catch (ArithmeticException e) {
            outputLog.add("Division by zero");
        } catch (Exception e) {
            outputLog.add("An exception occurred (" + e.getClass().getSimpleName() + ")");
        } finally {
            outputLog.add("Entering second finally");
        }

        return outputLog;
    }

    public String runExceptionBlocksAsText() {
        return String.join(System.lineSeparator(), runExceptionBlocks());
    }

    public static void main(String[] args) {
        ExceptionTest test = new ExceptionTest();
        System.out.println(test.runExceptionBlocksAsText());
    }
}