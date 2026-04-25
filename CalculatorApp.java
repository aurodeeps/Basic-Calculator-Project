import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class CalculatorApp {
    private static final Color SURFACE = new Color(245, 247, 250);
    private static final Color TEXT_DARK = new Color(15, 23, 42);
    private static final Color TEXT_LIGHT = Color.WHITE;
    private static final Color DIGIT_BG = Color.WHITE;
    private static final Color DIGIT_BORDER = new Color(203, 213, 225);
    private static final Color OPERATION_BG = new Color(37, 99, 235);
    private static final Color OPERATION_BORDER = new Color(29, 78, 216);
    private static final Color CLEAR_BG = new Color(220, 38, 38);
    private static final Color CLEAR_BORDER = new Color(185, 28, 28);
    private static final Color ACTION_BG = new Color(71, 85, 105);
    private static final Color ACTION_BORDER = new Color(51, 65, 85);
    private static final Color EQUALS_BG = new Color(5, 150, 105);
    private static final Color EQUALS_BORDER = new Color(4, 120, 87);
    private static final Color ALT_BG = new Color(234, 88, 12);
    private static final Color ALT_BORDER = new Color(194, 65, 12);

    private final CalculatorEngine engine = new CalculatorEngine();
    private JTextField display;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            setSystemLookAndFeel();
            new CalculatorApp().createAndShow();
        });
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Default Swing look and feel is fine if the system theme is unavailable.
        }
    }

    private void createAndShow() {
        JFrame frame = new JFrame("Basic Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(360, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(12, 12));

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        root.setBackground(SURFACE);

        display = new JTextField(engine.getDisplay());
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Segoe UI", Font.BOLD, 30));
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 214, 220)),
            BorderFactory.createEmptyBorder(18, 12, 18, 12)
        ));

        JPanel buttons = new JPanel(new GridLayout(5, 4, 10, 10));
        buttons.setBackground(root.getBackground());

        addButton(buttons, "C", () -> engine.clear(), CLEAR_BG, TEXT_DARK, CLEAR_BORDER);
        addButton(buttons, "back", () -> engine.backspace(), ACTION_BG, TEXT_DARK, ACTION_BORDER);
        addButton(buttons, "+/-", () -> engine.toggleSign(), ACTION_BG, TEXT_DARK, ACTION_BORDER);
        addButton(buttons, "/", () -> engine.setOperation("/"), OPERATION_BG, TEXT_DARK, OPERATION_BORDER);

        addDigitButton(buttons, "7");
        addDigitButton(buttons, "8");
        addDigitButton(buttons, "9");
        addButton(buttons, "*", () -> engine.setOperation("*"), OPERATION_BG, TEXT_DARK, OPERATION_BORDER);

        addDigitButton(buttons, "4");
        addDigitButton(buttons, "5");
        addDigitButton(buttons, "6");
        addButton(buttons, "-", () -> engine.setOperation("-"), OPERATION_BG, TEXT_DARK, OPERATION_BORDER);

        addDigitButton(buttons, "1");
        addDigitButton(buttons, "2");
        addDigitButton(buttons, "3");
        addButton(buttons, "+", () -> engine.setOperation("+"), OPERATION_BG, TEXT_DARK, OPERATION_BORDER);

        addButton(buttons, "0", () -> engine.inputDigit("0"), DIGIT_BG, TEXT_DARK, DIGIT_BORDER);
        addButton(buttons, ".", () -> engine.inputDecimal(), DIGIT_BG, TEXT_DARK, DIGIT_BORDER);
        addButton(buttons, "=", this::showResult, EQUALS_BG, TEXT_DARK, EQUALS_BORDER);
        addButton(buttons, "CE", () -> engine.clear(), ALT_BG, TEXT_DARK, ALT_BORDER);

        root.add(display, BorderLayout.NORTH);
        root.add(buttons, BorderLayout.CENTER);
        frame.setContentPane(root);
        frame.setVisible(true);
    }

    private void addDigitButton(JPanel panel, String digit) {
        addButton(panel, digit, () -> engine.inputDigit(digit), DIGIT_BG, TEXT_DARK, DIGIT_BORDER);
    }

    private void addButton(JPanel panel, String label, Runnable action, Color background, Color foreground, Color borderColor) {
        JButton button = new JButton(label);
        button.setFont(new Font("Segoe UI", Font.BOLD, 20));
        button.setFocusPainted(false);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(borderColor, 2));
        button.addActionListener(event -> {
            try {
                action.run();
                refreshDisplay();
            } catch (ArithmeticException ex) {
                display.setText(ex.getMessage());
            }
        });
        panel.add(button);
    }

    private void showResult() {
        engine.calculateResult();
    }

    private void refreshDisplay() {
        display.setText(engine.getDisplay());
    }
}
