package ru.mirea.блок5.task22.opt3;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

public class CalculatorView extends JFrame {
    private final JLabel expressionLabel = new JLabel(" ", SwingConstants.RIGHT);
    private final JLabel resultLabel = new JLabel(" ", SwingConstants.RIGHT);

    private final JButton[] digitButtons = new JButton[10];
    private JButton pointButton;
    private JButton plusButton;
    private JButton minusButton;
    private JButton multiplyButton;
    private JButton divideButton;
    private JButton spaceButton;
    private JButton backspaceButton;
    private JButton clearButton;
    private JButton equalsButton;

    public CalculatorView() {
        super("RPN Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        JPanel display = new JPanel(new GridLayout(2, 1));
        display.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        expressionLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));
        resultLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        resultLabel.setForeground(new Color(0, 100, 0));
        display.add(expressionLabel);
        display.add(resultLabel);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 5, 5));
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        for (int i = 0; i < 10; i++) {
            digitButtons[i] = new JButton(String.valueOf(i));
        }
        pointButton = new JButton(".");
        plusButton = new JButton("+");
        minusButton = new JButton("-");
        multiplyButton = new JButton("*");
        divideButton = new JButton("/");
        spaceButton = new JButton("space");
        backspaceButton = new JButton("←");
        clearButton = new JButton("C");
        equalsButton = new JButton("=");

        buttons.add(clearButton);
        buttons.add(backspaceButton);
        buttons.add(spaceButton);
        buttons.add(new JLabel());
        buttons.add(digitButtons[7]);
        buttons.add(digitButtons[8]);
        buttons.add(digitButtons[9]);
        buttons.add(divideButton);
        buttons.add(digitButtons[4]);
        buttons.add(digitButtons[5]);
        buttons.add(digitButtons[6]);
        buttons.add(multiplyButton);
        buttons.add(digitButtons[1]);
        buttons.add(digitButtons[2]);
        buttons.add(digitButtons[3]);
        buttons.add(minusButton);
        buttons.add(digitButtons[0]);
        buttons.add(pointButton);
        buttons.add(equalsButton);
        buttons.add(plusButton);

        add(display, BorderLayout.NORTH);
        add(buttons, BorderLayout.CENTER);

        setSize(320, 320);
        setLocationRelativeTo(null);
    }

    public JLabel getExpressionLabel() {
        return expressionLabel;
    }

    public JLabel getResultLabel() {
        return resultLabel;
    }

    public JButton[] getDigitButtons() {
        return digitButtons;
    }

    public JButton getPointButton() {
        return pointButton;
    }

    public JButton getPlusButton() {
        return plusButton;
    }

    public JButton getMinusButton() {
        return minusButton;
    }

    public JButton getMultiplyButton() {
        return multiplyButton;
    }

    public JButton getDivideButton() {
        return divideButton;
    }

    public JButton getSpaceButton() {
        return spaceButton;
    }

    public JButton getBackspaceButton() {
        return backspaceButton;
    }

    public JButton getClearButton() {
        return clearButton;
    }

    public JButton getEqualsButton() {
        return equalsButton;
    }
}
