package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class ent {
    @FXML
    public TextField insere;
    @FXML
    public Label Result;

    @FXML
    public Label onHelloButtonClick() {
        String S ;
        if (Integer.parseInt(insere.getText()) % 2 == 0) {
            Result.setText ("O numero inserido é par");
        } else {
            Result.setText("O numero inserido é impar");
        }
        return Result;


    }
}



