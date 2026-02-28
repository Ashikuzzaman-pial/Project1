package mainpackage.project;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to OOP Tutorial new class");

        System.out.println("10");

        System.out.print("GitHub");

    }
}