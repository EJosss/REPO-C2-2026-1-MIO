package pe.edu.upeu.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField txtNum1;

    @FXML
    private TextField txtNum2;

    @FXML
    private Label lblResultado;

    @FXML
    void ejecutarSumar(ActionEvent event) {
        calcular("+");
    }

    @FXML
    void ejecutarRestar(ActionEvent event) {
        calcular("-");
    }

    @FXML
    void ejecutarMultiplicar(ActionEvent event) {
        calcular("*");
    }

    @FXML
    void ejecutarDividir(ActionEvent event) {
        calcular("/");
    }

    // Método centralizado para no repetir código
    private void calcular(String operacion) {
        try {
            double n1 = Double.parseDouble(txtNum1.getText());
            double n2 = Double.parseDouble(txtNum2.getText());
            double resultado = 0;

            switch (operacion) {
                case "+": resultado = n1 + n2; break;
                case "-": resultado = n1 - n2; break;
                case "*": resultado = n1 * n2; break;
                case "/":
                    if (n2 == 0) {
                        lblResultado.setText("Error");
                        return;
                    }
                    resultado = n1 / n2;
                    break;
            }
            lblResultado.setText(String.valueOf(resultado));
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingresa N°");
        }
    }
}