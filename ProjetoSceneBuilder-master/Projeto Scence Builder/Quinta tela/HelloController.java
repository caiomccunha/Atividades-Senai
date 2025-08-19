package org.example.demo4;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    public Label Result;
    @FXML
    public TextField num;

    @FXML
    protected void onHelloButtonClick() {
        double soma;
        Integer.parseInt(num.getText());
        soma = (Integer.parseInt(num.getText() )*1.8)  +32 ;
        Result.setText("Resultado = " + soma);




    }
}