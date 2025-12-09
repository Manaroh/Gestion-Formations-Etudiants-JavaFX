package com.formation.student.atelierformationetudiant.controller;

import com.formation.student.atelierformationetudiant.dao.FormationDAO;
import com.formation.student.atelierformationetudiant.dao.StudentDAO;
import com.formation.student.atelierformationetudiant.model.Formation;
import com.formation.student.atelierformationetudiant.model.Student;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class EditStudentController {

    public static Student studentToEdit; // récupère données depuis MainController

    @FXML private TextField txtId;
    @FXML private TextField txtName;
    @FXML private TextField txtMoy;
    @FXML private ComboBox<Formation> comboFormationEdit;

    @FXML
    public void initialize(){
        comboFormationEdit.getItems().addAll(FormationDAO.getAll());

        // Affichage valeurs actuelles
        txtId.setText(studentToEdit.getId());
        txtName.setText(studentToEdit.getName());
        txtMoy.setText(String.valueOf(studentToEdit.getMoyenne()));

        // sélectionner formation existante
        comboFormationEdit.getItems()
                .stream()
                .filter(f -> f.getId().equals(studentToEdit.getFormationId()))
                .findFirst()
                .ifPresent(comboFormationEdit::setValue);
    }

    @FXML
    public void updateStudent(){
        try{
            float moy = Float.parseFloat(txtMoy.getText());

            if(moy < 0 || moy > 20){
                new Alert(Alert.AlertType.ERROR,
                        "La moyenne doit être entre 0 et 20 !").show();
                return;
            }

            Student s = new Student(
                    txtId.getText(),
                    txtName.getText(),
                    moy,
                    comboFormationEdit.getValue().getId(),
                    0
            );

            StudentDAO.updateStudent(s);
            ((Stage)txtId.getScene().getWindow()).close();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
