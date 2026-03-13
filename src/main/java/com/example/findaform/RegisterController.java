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

    @FXML private RadioButton less, fourFootTen, fiveFootOne, fiveFootFour, fiveFootSeven, fiveFootTen, sixFootOne, sixFootFour, sixFootSeven, otherHeightOption, oneHundred, oneHundredThirty, oneHundredSixty, oneHundredEighty, twoHundred, twoHundredTwenty, twoHundredThirty, twoHundredFourty, twoHundredSixty, twoHundredEighty, threeHundred, otherWeightOption;

    @FXML private TextField otherHeight;
    @FXML private TextField otherWeight;

    @FXML private Button submitButton;
    @FXML private Button recordsButton;

    @FXML
    public void initialize() {
        Height = new ToggleGroup();
        Weight = new ToggleGroup();

        less.setUserData("4'9`` or less");
        fourFootTen.setUserData("4'10`` - 5'");
        fiveFootOne.setUserData("5'1`` - 5'3``");
        fiveFootFour.setUserData("5'4`` - 5'6``");
        fiveFootSeven.setUserData("5'7`` - 5'9``");
        fiveFootTen.setUserData("5'10`` - 6'");
        sixFootOne.setUserData("6'1`` - 6'3``");
        sixFootFour.setUserData("6'4`` - 6'6``");
        sixFootSeven.setUserData("6'7`` - 6'9``");
        otherHeightOption.setUserData("Other :");

        oneHundred.setUserData("100 - 129 Ibs");
        oneHundredThirty.setUserData("130 - 159 Ibs");
        oneHundredSixty.setUserData("160 - 179 Ibs");
        oneHundredEighty.setUserData("180 - 199 Ibs");
        twoHundred.setUserData("200 - 219 Ibs");
        twoHundredTwenty.setUserData("220 - 229 Ibs");
        twoHundredThirty.setUserData("230 - 239 Ibs");
        twoHundredFourty.setUserData("240 - 250 Ibs");
        twoHundredSixty.setUserData("260 - 279 Ibs");
        twoHundredEighty.setUserData("280 - 299 Ibs");
        threeHundred.setUserData("300 - 329 Ibs");
        otherWeightOption.setUserData("Other :");

        otherHeight.setDisable(true);
        otherWeight.setDisable(true);

        Height.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == otherHeightOption) {
                otherHeight.setDisable(false);
                otherHeight.requestFocus();
            } else {
                otherHeight.clear();
                otherHeight.setDisable(true);
            }
        });

        Weight.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle == otherWeightOption) {
                otherWeight.setDisable(false);
                otherWeight.requestFocus();
            } else {
                otherWeight.clear();
                otherWeight.setDisable(true);
            }
        });
    }

    @FXML
    public void showRecords(ActionEvent event) throws Exception {
        Window owner = recordsButton.getScene().getWindow();

        JDBCDao jdbcDao = new JDBCDao();
        jdbcDao.retrieveRecords();
    }

    @FXML
    public void register(ActionEvent event) throws SQLException {
        Window owner = submitButton.getScene().getWindow();

        System.out.println(studentId.getText());
        System.out.println(fullName.getText());
        System.out.println(shop.getText());

        Toggle selectedHeight = Height.getSelectedToggle();
        Toggle selectedWeight = Weight.getSelectedToggle();

        if (fullName.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please enter your name.");
            return;
        }

        if (studentId.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please enter your student id.");
            return;
        }

        if (shop.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, owner, "Form Error!", "Please enter your shop.");
            return;
        }

        String student = studentId.getText();
        String studentFullName = fullName.getText();
        String studentShop = shop.getText();

        String studentHeight = (selectedHeight != null) ? selectedHeight.getUserData().toString() : "";
        if (selectedHeight == otherHeightOption) {
            studentHeight += otherHeight.getText();
        }

        String studentWeight =  (selectedWeight != null) ? selectedWeight.getUserData().toString() : "";
        if (selectedWeight == otherWeightOption) {
            studentWeight += otherWeight.getText();
        }

        JDBCDao jdbcDao = new JDBCDao();
        jdbcDao.insertRecord(student, studentFullName, studentShop, studentHeight, studentWeight);

        showAlert(Alert.AlertType.CONFIRMATION, owner, "Registration Successful!", "Welcome " + fullName.getText());
    }

    private static void showAlert(Alert.AlertType alertType, Window owner, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(owner);
        alert.show();
    }
}