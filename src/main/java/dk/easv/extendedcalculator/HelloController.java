package dk.easv.extendedcalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {


    @FXML
    private Label lblDisplay;
    @FXML
    private boolean operationstatus = false;

    private String operator;

    @FXML
    private int Input1;

    @FXML
    private int Input2;

    private int symbol=0;

    @FXML
    private void onBtnEqualsClick(ActionEvent actionEvent) {
        Input2= Integer.parseInt(lblDisplay.getText());
        if (symbol==1){
            lblDisplay.setText(Input1+Input2+"");}


        else if(symbol==2){
            lblDisplay.setText(Input1-Input2+"");

        }
        else if(symbol==3)
            lblDisplay.setText(Input1*Input2+"");
        else if (symbol==4) {
            lblDisplay.setText(Input1/Input2+"");
        }



    }
    @FXML
    private void onBtnPlusClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());
        symbol = 1;

    }
    @FXML
    private void onBtnMinusClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());
        symbol=2;

    }
    @FXML
    private void onBtnMultiplyClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());

        symbol=3;

    }
    @FXML
    private void onBtnDivideClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());
        symbol=4;
    }
    @FXML
    private void onBtnPercentClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());
        symbol = 5;

    }

    @FXML
    private void onBtnPlusMinusClick(ActionEvent actionEvent) {
        Input1 = Integer.parseInt(lblDisplay.getText());

        symbol=6;

    }


    @FXML
    private void onBtnZeroClick(ActionEvent actionEvent) {

            lblDisplay.setText("0");
    }



    @FXML
    private void onBtnOneClick(ActionEvent actionEvent) {
        lblDisplay.setText("1");

    }

    @FXML
    private void onBtnTwoClick(ActionEvent actionEvent) {
        lblDisplay.setText("2");

    }

    @FXML
    private void onBtnThreeClick(ActionEvent actionEvent) {
        lblDisplay.setText("3");

    }

    @FXML
    private void onBtnCommaClick(ActionEvent actionEvent) {
        lblDisplay.setText(",");

    }



    @FXML
    private void onBtnSixClick(ActionEvent actionEvent) {
        lblDisplay.setText("6");

    }

    @FXML
    private void onBtnFiveClick(ActionEvent actionEvent) {
        lblDisplay.setText("5");

    }

    @FXML
    private void onBtnFourClick(ActionEvent actionEvent) {
        lblDisplay.setText("4");

    }



    @FXML
    private void onBtnNineClick(ActionEvent actionEvent) {
        lblDisplay.setText("9");

    }

    @FXML
    private void onBtnEightClick(ActionEvent actionEvent) {
        lblDisplay.setText("8");

    }

    @FXML
    private void onBtnSevenClick(ActionEvent actionEvent) {
        lblDisplay.setText("7");

    }




    @FXML
    private void onBtnClearClick(ActionEvent actionEvent) {

    }
}
