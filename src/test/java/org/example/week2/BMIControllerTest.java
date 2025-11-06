package org.example.week2;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class BMIControllerTest {

    private BMIController controller;

    @BeforeAll
    public static void initToolkit() {
        Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() {
        controller = new BMIController();

        controller.lblWeight = new Label();
        controller.lblHeight = new Label();
        controller.lblResult = new Label();
        controller.txtWeight = new TextField();
        controller.txtHeight = new TextField();
        controller.btnCalculate = new Button();
        controller.button_EN = new Button();
        controller.button_FR = new Button();
        controller.button_UR = new Button();
        controller.button_VN = new Button();

        // Mock localized strings (instead of loading from DB)
        Map<String, String> mockStrings = new HashMap<>();
        mockStrings.put("weight", "Weight (kg)");
        mockStrings.put("height", "Height (cm)");
        mockStrings.put("calculate", "Calculate");
        mockStrings.put("result", "Your BMI is");
        mockStrings.put("invalid", "Invalid input");

        controller.localizedStrings = mockStrings;

        controller.initialize();
    }

    @Test
    public void testCalculateBMI_validInput() {
        controller.txtWeight.setText("70");
        controller.txtHeight.setText("175");

        controller.onCalculateClick(new ActionEvent());

        String resultText = controller.lblResult.getText();
        assertTrue(resultText.contains("Your BMI is"), "Should contain result prefix");

        String numericPart = resultText.replaceAll("[^0-9.,]", "").replace(',', '.');
        double bmi = Double.parseDouble(numericPart);

        assertEquals(22.86, bmi, 0.01, "BMI should be approximately 22.86");
    }

    @Test
    public void testCalculateBMI_invalidInput() {
        controller.txtWeight.setText("abc");
        controller.txtHeight.setText("175");

        controller.onCalculateClick(new ActionEvent());

        String resultText = controller.lblResult.getText();
        assertTrue(resultText.toLowerCase().contains("invalid"),
                "Should display invalid input message");
    }

    @Test
    public void testSetLanguage_EN() {
        controller.onENClick(null);
        assertEquals("Weight (kg)", controller.lblWeight.getText());
        assertEquals("Height (cm)", controller.lblHeight.getText());
    }

    @Test
    public void testSetLanguage_FR() {
        controller.onFRClick(null);
        assertNotNull(controller.lblWeight.getText());
        assertNotNull(controller.lblHeight.getText());
    }

    @Test
    public void testSetLanguageHandlesExceptionGracefully() {
        controller.localizedStrings = null;
        controller.lblResult.setText("");

        assertDoesNotThrow(() -> controller.onENClick(null),
                "Controller should handle language errors gracefully");
    }
}
