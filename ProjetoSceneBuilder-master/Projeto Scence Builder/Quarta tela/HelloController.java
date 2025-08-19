package org.example.demo3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    public TextField N1;

    @FXML
    public TextField N2;

    @FXML
    public Label Resultado;


    @FXML
    public void Add () {
        int soma = Integer.parseInt(N1.getText()) + Integer.parseInt(N2.getText());
        Resultado.setText("Resultado da soma: " + soma);
    }
    @FXML
    public void Sbb () {
        int subtrair = Integer.parseInt(N1.getText()) - Integer.parseInt(N2.getText());
        Resultado.setText("Resultado da Subtracao: " + subtrair);
    }

    @FXML
    public void Mpp () {
        int multiplicar = Integer.parseInt(N1.getText()) * Integer.parseInt(N2.getText());
        Resultado.setText("Resultado da Mutiplicacao: " + multiplicar);

    }
    @FXML
    public void Dvv () {
        int dividir = Integer.parseInt(N1.getText()) / Integer.parseInt(N2.getText());
        Resultado.setText("Resultado da Divisão: " + dividir);
    }
}