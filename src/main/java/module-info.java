module com.formation.student.atelierformationetudiant {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.formation.student.atelierformationetudiant to javafx.fxml;
    opens com.formation.student.atelierformationetudiant.controller to javafx.fxml;
    opens com.formation.student.atelierformationetudiant.model to javafx.base;

    exports com.formation.student.atelierformationetudiant;
    exports com.formation.student.atelierformationetudiant.controller;
}
