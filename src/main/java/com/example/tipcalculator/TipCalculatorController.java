package com.example.tipcalculator;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class TipCalculatorController {
    // formatters for currency and percentages
    private static final NumberFormat currency =
            NumberFormat.getCurrencyInstance();
    private static final NumberFormat percent =
            NumberFormat.getPercentInstance();

    private BigDecimal tipPercentage = new BigDecimal(0.15);

    // GUI controls defined in FXML and used by the controller's code
    @FXML
    private TextField amountTextField;

    @FXML
    private Label tipPercentageLabel;

    @FXML
    private Slider tipPercentageSlider;

    @FXML
    private TextField tipTextField;

    @FXML
    private TextField totalTextField;

    // calculates and displays the tip and total amounts
    @FXML
    private void calculate() {
        try {
            BigDecimal amount = new BigDecimal(amountTextField.getText());
            BigDecimal tip = amount.multiply(tipPercentage);
            BigDecimal total = amount.add(tip);

            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            tipTextField.setText("");
            totalTextField.setText("");
        }
    }

    // called by FXMLLoader to initialize the controller
    public void initialize() {
        currency.setRoundingMode(RoundingMode.HALF_UP);

        // bind the label text directly to the slider's value (e.g., "15%")
        tipPercentageLabel.textProperty().bind(
                tipPercentageSlider.valueProperty().divide(100).asString("%.0f%%")
        );

        // recalculate whenever the slider value changes
        tipPercentageSlider.valueProperty().addListener(
                (ObservableValue<? extends Number> ov, Number oldValue, Number newValue) -> {
                    tipPercentage = BigDecimal.valueOf(newValue.doubleValue() / 100.0);
                    calculate();
                }
        );

        // recalculate whenever the amount text changes
        amountTextField.textProperty().addListener(
                (ObservableValue<? extends String> ov, String oldValue, String newValue) -> {
                    calculate();
                }
        );
    }
}