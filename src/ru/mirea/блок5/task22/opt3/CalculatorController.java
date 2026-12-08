package ru.mirea.блок5.task22.opt3;

import javax.swing.JButton;

public class CalculatorController {
    private final CalculatorModel model;
    private final CalculatorView view;

    public CalculatorController(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
        bindButtons();
        refresh();
    }

    private void bindButtons() {
        for (JButton button : view.getDigitButtons()) {
            String digit = button.getText();
            button.addActionListener(e -> {
                model.append(digit);
                refresh();
            });
        }
        view.getPointButton().addActionListener(e -> {
            model.append(".");
            refresh();
        });
        view.getPlusButton().addActionListener(e -> insertOperator("+"));
        view.getMinusButton().addActionListener(e -> insertOperator("-"));
        view.getMultiplyButton().addActionListener(e -> insertOperator("*"));
        view.getDivideButton().addActionListener(e -> insertOperator("/"));
        view.getSignButton().addActionListener(e -> {
            model.toggleSign();
            refresh();
        });
        view.getOpenBracketButton().addActionListener(e -> {
            model.append("(");
            refresh();
        });
        view.getCloseBracketButton().addActionListener(e -> {
            model.append(")");
            refresh();
        });
        view.getBackspaceButton().addActionListener(e -> {
            model.backspace();
            refresh();
        });
        view.getClearButton().addActionListener(e -> {
            model.clear();
            refresh();
        });
        view.getEqualsButton().addActionListener(e -> {
            model.evaluate();
            refresh();
        });
    }

    private void insertOperator(String operator) {
        model.insertOperator(operator);
        refresh();
    }

    private void refresh() {
        view.getExpressionLabel().setText(
                model.getExpression().isBlank() ? " " : model.getExpression());
        view.getResultLabel().setText(
                model.getResult().isBlank() ? " " : model.getResult());
    }
}
