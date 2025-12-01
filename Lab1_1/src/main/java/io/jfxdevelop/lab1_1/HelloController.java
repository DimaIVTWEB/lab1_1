package io.jfxdevelop.lab1_1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private Label welcomeText;

    @FXML
    private TextField number1Field;

    @FXML
    private TextField number2Field;

    @FXML
    private TextField number3Field;

    @FXML
    private Label resultLabel;

    // Метод для вычисления среднего
    @FXML
    protected void calculateAverage() {
        try {
            double num1 = Double.parseDouble(number1Field.getText().trim());
            double num2 = Double.parseDouble(number2Field.getText().trim());
            double num3 = Double.parseDouble(number3Field.getText().trim());

            double average = (num1 + num2 + num3) / 3.0;

            resultLabel.setText("Среднее арифметическое: " + String.format("%.2f", average));

        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите корректные числа!");
        }
    }
}