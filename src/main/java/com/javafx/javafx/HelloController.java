package com.javafx.javafx;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;


    private char newSymbol = 'X';

    private char[][] gameFinished = new char[3][3];

    @FXML
    void btnClick(ActionEvent event) {
        Button btn = (Button) event.getSource();

        int row = GridPane.getRowIndex(btn) == null ? 0 : GridPane.getRowIndex(btn);
        int col = GridPane.getColumnIndex(btn) == null ? 0 : GridPane.getColumnIndex(btn);

        gameFinished[row][col] = newSymbol;
        System.out.println(row + " " + col);

        btn.setText(String.valueOf(newSymbol));
        newSymbol = (newSymbol == 'X') ? 'O' : 'X';
    }

    @FXML
    void initialize() {

    }

}
