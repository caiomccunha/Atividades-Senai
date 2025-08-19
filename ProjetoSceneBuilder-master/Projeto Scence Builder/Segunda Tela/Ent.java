package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import javax.swing.*;

public class Ent {

    @FXML
    public Button Botao1;

    @FXML
    public Button Botao2;

    @FXML
    public Button Botao3;

    @FXML
    public Button Botao4;

    @FXML

    public Label Prec1;

    @FXML

    public Label Prec2;
    @FXML

    public Label Prec3;
    @FXML

    public Label Prec4;




    @FXML
    public void Ab1() {
        Prec1.setText("R$25.00");


    }

    @FXML
    public Label Ab2(ActionEvent event) {
        Prec2.setText("R$10.00");
        return Prec2;
    }

    @FXML
    public Label Ab3(ActionEvent event) {
        Prec3.setText("R$15.00");
        return Prec3;
    }

    @FXML
    public Label Ab4(ActionEvent event) {
        Prec4.setText("R$30.00");
        return Prec4;
    }
}














