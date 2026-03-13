package com.example.findaform;

import java.sql.Connection;
import java.sql.SQLException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Window;

public class RegisterController {
    @FXML private TextField studentId;
    @FXML private TextField fullName;
    @FXML private TextField shop;
    @FXML private ToggleGroup Height;
    @FXML private ToggleGroup Weight;

    @FXML private RadioButton less;
    @FXML private RadioButton fourFootTen;
    @FXML private RadioButton fiveFootOne;
    @FXML private RadioButton fiveFootFour;
    @FXML private RadioButton fiveFootSeven;
    @FXML private RadioButton fiveFootTen;
    @FXML private RadioButton sixFootOne;
    @FXML private RadioButton sixFootFour;
    @FXML private RadioButton sixFootSeven;
    @FXML private RadioButton otherHeightOption;
    @FXML private TextField otherHeight;

    @FXML private RadioButton oneHundred;
    @FXML private RadioButton oneHundredThirty;
    @FXML private RadioButton oneHundredSixty;
    @FXML private RadioButton oneHundredEighty;
    @FXML private RadioButton twoHundred;
    @FXML private RadioButton twoHundredTwenty;
    @FXML private RadioButton twoHundredThirty;
    @FXML private RadioButton twoHundredFourty;
    @FXML private RadioButton twoHundredSixty;
    @FXML private RadioButton twoHundredEighty;
    @FXML private RadioButton threeHundred;
    @FXML private RadioButton otherWeightOption;
    @FXML private TextField otherWeight;


}