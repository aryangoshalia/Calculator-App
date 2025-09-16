package com.aryan.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class CalculatorController {

    @FXML
    private TextField display;

    @FXML
    private ListView<String> historyList;

    private final StringBuilder input = new StringBuilder();
    private final CalculatorModel model = new CalculatorModel();

    private boolean lastPressedEquals = false;

    @FXML
    private void onNumberClick(ActionEvent event) {
        if (lastPressedEquals) {
            // Start new calculation
            input.setLength(0);
            lastPressedEquals = false;
        }
        String value = ((Button) event.getSource()).getText();
        input.append(value);
        display.setText(input.toString());
    }

    @FXML
    private void onOperatorClick(ActionEvent event) {
        if (input.length() == 0) return; // no operator first
        char lastChar = input.charAt(input.length() - 1);
        if ("+-*/".indexOf(lastChar) != -1) return; // prevent double operators

        if (lastPressedEquals) lastPressedEquals = false;

        String value = ((Button) event.getSource()).getText();
        input.append(value);
        display.setText(input.toString());
    }

    @FXML
    private void onClearClick() {
        input.setLength(0);
        display.clear();
        lastPressedEquals = false;
    }

    @FXML
    private void onEqualsClick() {
        try {
            String expression = input.toString().trim();
            if (expression.isEmpty()) return;

            double result = model.evaluate(expression);

            // Add to history
            historyList.getItems().add(expression + " = " + result);

            // Show result and mark equals pressed
            display.setText(String.valueOf(result));
            input.setLength(0);
            input.append(result); // keep result in input if user wants to continue
            lastPressedEquals = true;
        } catch (Exception e) {
            display.setText("Error");
            input.setLength(0);
            lastPressedEquals = false;
        }
    }

    @FXML
    private void onClearHistoryClick() {
        historyList.getItems().clear();
    }
}
