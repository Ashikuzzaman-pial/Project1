module mainpackage.project {
    requires javafx.controls;
    requires javafx.fxml;


    opens mainpackage.project to javafx.fxml;
    exports mainpackage.project;
}