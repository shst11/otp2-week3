package org.example.week2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Map;

public class BMIController {

    @FXML
    public Label lblWeight;

    @FXML
    public Label lblHeight;

    @FXML
    public Label lblResult;

    @FXML
    public TextField txtWeight;

    @FXML
    public TextField txtHeight;

    @FXML
    public Button btnCalculate;

    @FXML
    public Button button_EN;

    @FXML
    public Button button_FR;

    @FXML
    public Button button_UR;

    @FXML
    public Button button_VN;

    public Map<String, String> localizedStrings;

    public Locale currentLocale;

    public void initialize() {
        setLanguage(new Locale("en", "US"));
    }

    @FXML
    public void onENClick(ActionEvent actionEvent) {
        setLanguage(new Locale("en", "US"));
    }

    @FXML
    public void onFRClick(ActionEvent actionEvent) {
        setLanguage(new Locale("fr", "FR"));
    }

    @FXML
    public void onURClick(ActionEvent actionEvent) {
        setLanguage(new Locale("ur", "PK"));
    }

    @FXML
    public void onVNClick(ActionEvent actionEvent) {
        setLanguage(new Locale("vi", "VN"));
    }

    private void setLanguage(Locale locale) {
        lblResult.setText("");
        currentLocale = locale;

        localizedStrings = LocalizationService.getLocalizedStrings(locale);

        lblWeight.setText(localizedStrings.getOrDefault("weight", "Weight"));
        lblHeight.setText(localizedStrings.getOrDefault("height", "Height"));
        btnCalculate.setText(localizedStrings.getOrDefault("calculate", "Calculate"));

        button_EN.setText(localizedStrings.getOrDefault("button_EN", "EN"));
        button_FR.setText(localizedStrings.getOrDefault("button_FR", "FR"));
        button_UR.setText(localizedStrings.getOrDefault("button_UR", "UR"));
        button_VN.setText(localizedStrings.getOrDefault("button_VN", "VN"));
    }

    @FXML
    public void onCalculateClick(ActionEvent actionEvent) {
        try {
            double weight = Double.parseDouble(txtWeight.getText());
            double heightCm = Double.parseDouble(txtHeight.getText());
            double heightM = heightCm / 100.0;
            double bmi = weight / (heightM * heightM);

            DecimalFormat df = new DecimalFormat("#0.00");
            lblResult.setText(localizedStrings.getOrDefault("result", "Your BMI is") + " " + df.format(bmi));

            String language = currentLocale.getLanguage();
            BMIResultService.saveResult(weight, heightCm, bmi, language);

        } catch (NumberFormatException e) {
            lblResult.setText(localizedStrings.getOrDefault("invalid", "Invalid input"));
        }
    }

}
