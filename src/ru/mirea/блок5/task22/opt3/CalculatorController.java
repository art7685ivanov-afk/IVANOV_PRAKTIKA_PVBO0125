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
            bindInsert(button);
        }
        bindInsert(view.getPointButton());
        bindInsert(view.getPlusButton());
        bindInsert(view.getMinusButton());
        bindInsert(view.getMultiplyButton());
        bindInsert(view.getDivideButton());

        view.getSpaceButton().addActionListener(e -> {
            model.append(" ");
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

    private void bindInsert(JButton button) {
        String text = button.getText();
        button.addActionListener(e -> {
            model.append(text);
            refresh();
        });
    }

    private void refresh() {
        view.getExpressionLabel().setText(
                model.getExpression().isBlank() ? " " : model.getExpression());
        view.getResultLabel().setText(
                model.getResult().isBlank() ? " " : model.getResult());
    }
}
