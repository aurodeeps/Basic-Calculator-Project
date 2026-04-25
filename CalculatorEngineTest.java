public class CalculatorEngineTest {
    public static void main(String[] args) {
        testAddition();
        testChainedOperations();
        testDecimalMath();
        testToggleSign();
        testBackspace();
        testDivideByZero();
        System.out.println("All CalculatorEngine tests passed.");
    }

    private static void testAddition() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("8");
        engine.setOperation("+");
        engine.inputDigit("5");
        engine.calculateResult();
        assertEquals("13", engine.getDisplay(), "addition");
    }

    private static void testChainedOperations() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("9");
        engine.setOperation("-");
        engine.inputDigit("2");
        engine.setOperation("*");
        engine.inputDigit("3");
        engine.calculateResult();
        assertEquals("21", engine.getDisplay(), "chained operations");
    }

    private static void testDecimalMath() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("7");
        engine.inputDecimal();
        engine.inputDigit("5");
        engine.setOperation("/");
        engine.inputDigit("2");
        engine.calculateResult();
        assertEquals("3.75", engine.getDisplay(), "decimal division");
    }

    private static void testToggleSign() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("4");
        engine.toggleSign();
        assertEquals("-4", engine.getDisplay(), "toggle sign");
    }

    private static void testBackspace() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("1");
        engine.inputDigit("2");
        engine.inputDigit("3");
        engine.backspace();
        assertEquals("12", engine.getDisplay(), "backspace");
    }

    private static void testDivideByZero() {
        CalculatorEngine engine = new CalculatorEngine();
        engine.inputDigit("5");
        engine.setOperation("/");
        engine.inputDigit("0");
        try {
            engine.calculateResult();
            throw new AssertionError("divide by zero should throw");
        } catch (ArithmeticException expected) {
            assertEquals("Cannot divide by zero.", expected.getMessage(), "divide by zero message");
        }
    }

    private static void assertEquals(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " failed: expected [" + expected + "] but found [" + actual + "]");
        }
    }
}
