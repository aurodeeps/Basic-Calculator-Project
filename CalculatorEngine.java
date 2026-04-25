import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculatorEngine {
    private String currentInput = "0";
    private BigDecimal storedValue = null;
    private String pendingOperation = null;
    private boolean startNewInput = true;

    public String getDisplay() {
        return currentInput;
    }

    public void inputDigit(String digit) {
        if (startNewInput || "0".equals(currentInput)) {
            currentInput = digit;
            startNewInput = false;
            return;
        }

        currentInput += digit;
    }

    public void inputDecimal() {
        if (startNewInput) {
            currentInput = "0.";
            startNewInput = false;
            return;
        }

        if (!currentInput.contains(".")) {
            currentInput += ".";
        }
    }

    public void setOperation(String operation) {
        BigDecimal inputValue = new BigDecimal(currentInput);

        if (storedValue == null || startNewInput) {
            storedValue = inputValue;
        } else if (pendingOperation != null) {
            storedValue = calculate(storedValue, inputValue, pendingOperation);
            currentInput = formatNumber(storedValue);
        }

        pendingOperation = operation;
        startNewInput = true;
    }

    public void calculateResult() {
        if (pendingOperation == null || storedValue == null) {
            return;
        }

        BigDecimal inputValue = new BigDecimal(currentInput);
        BigDecimal result = calculate(storedValue, inputValue, pendingOperation);
        currentInput = formatNumber(result);
        storedValue = null;
        pendingOperation = null;
        startNewInput = true;
    }

    public void toggleSign() {
        if ("0".equals(currentInput)) {
            return;
        }

        BigDecimal value = new BigDecimal(currentInput).negate();
        currentInput = formatNumber(value);
    }

    public void clear() {
        currentInput = "0";
        storedValue = null;
        pendingOperation = null;
        startNewInput = true;
    }

    public void backspace() {
        if (startNewInput) {
            return;
        }

        if (currentInput.length() <= 1 || (currentInput.length() == 2 && currentInput.startsWith("-"))) {
            currentInput = "0";
            startNewInput = true;
            return;
        }

        currentInput = currentInput.substring(0, currentInput.length() - 1);
    }

    private BigDecimal calculate(BigDecimal left, BigDecimal right, String operation) {
        return switch (operation) {
            case "+" -> left.add(right);
            case "-" -> left.subtract(right);
            case "*" -> left.multiply(right);
            case "/" -> divide(left, right);
            default -> throw new IllegalArgumentException("Unknown operation: " + operation);
        };
    }

    private BigDecimal divide(BigDecimal left, BigDecimal right) {
        if (BigDecimal.ZERO.compareTo(right) == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }

        return left.divide(right, 10, RoundingMode.HALF_UP).stripTrailingZeros();
    }

    private String formatNumber(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }
}
