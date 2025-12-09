package com.formation.student.atelierformationetudiant.controller;

import com.formation.student.atelierformationetudiant.dao.FormationDAO;
import com.formation.student.atelierformationetudiant.dao.StudentDAO;
import com.formation.student.atelierformationetudiant.model.Formation;
import com.formation.student.atelierformationetudiant.model.Student;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MainController {

    @FXML private ComboBox<Formation> comboFormation;
    @FXML private TableView<Student> tableStudent;
    @FXML private TableColumn<Student,String> colId;
    @FXML private TableColumn<Student,String> colName;
    @FXML private TableColumn<Student,Float> colMoy;
    @FXML private TableColumn<Student,Float> colMoyFormation;

    /* ================== INIT ================== */
    @FXML
    public void initialize(){
        // mapping colonnes -> attributs de Student
        colId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));
        colName.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        colMoy.setCellValueFactory(data ->
                new javafx.beans.property.SimpleFloatProperty(data.getValue().getMoyenne()).asObject());
        colMoyFormation.setCellValueFactory(d ->
                new javafx.beans.property.SimpleFloatProperty(d.getValue().getMoyenneFormation()).asObject());

        // charger formations dans la combo
        comboFormation.getItems().setAll(FormationDAO.getAll());
        comboFormation.setOnAction(e -> loadStudents());
    }

    private void loadStudents(){
        if (comboFormation.getValue() != null) {
            tableStudent.getItems().setAll(
                    StudentDAO.getByFormation(comboFormation.getValue().getId())
            );
        }
    }

    /* ============ ETUDIANTS ============ */

    // bouton "Ajouter étudiant"
    @FXML
    public void openAddWindow(){
        openWindow("add-student.fxml","Ajouter un étudiant");
        loadStudents();   // refresh après fermeture
    }

    // bouton "Modifier étudiant" (appelé par onAction="#editStudent" dans main.fxml)
    @FXML
    public void editStudent(){
        Student s = tableStudent.getSelectionModel().getSelectedItem();
        if(s == null){
            alert("Sélectionner un étudiant !", Alert.AlertType.WARNING);
            return;
        }

        // on met l'étudiant choisi dans un champ statique du contrôleur d'édition
        EditStudentController.studentToEdit = s;

        openWindow("edit-student.fxml","Modifier étudiant");
        loadStudents();   // refresh après modification
    }

    // bouton "Supprimer étudiant"
    @FXML
    public void deleteStudent(){
        Student s = tableStudent.getSelectionModel().getSelectedItem();
        if(s == null){
            alert("Sélectionner un étudiant !", Alert.AlertType.WARNING);
            return;
        }

        if(confirm("Supprimer " + s.getName() + " ?")){
            StudentDAO.deleteStudent(s.getId());
            loadStudents();
        }
    }

    /* ============ FORMATIONS (haut) ============ */

    @FXML
    public void addFormation(){
        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Ajouter une formation");
        dialog.setContentText("Nom de la formation :");

        dialog.showAndWait().ifPresent(name -> {
            if(name == null || name.isBlank()) return;
            String id = "F" + (int)(Math.random()*900 + 100);
            FormationDAO.add(new Formation(id, name));
            comboFormation.getItems().setAll(FormationDAO.getAll());
            comboFormation.getSelectionModel().selectLast();
        });
    }

    @FXML
    public void editFormation(){
        Formation f = comboFormation.getValue();
        if(f == null){
            alert("Sélectionner une formation !", Alert.AlertType.WARNING);
            return;
        }

        TextInputDialog dialog = new TextInputDialog(f.getName());
        dialog.setHeaderText("Modifier la formation");
        dialog.setContentText("Nouveau nom :");

        dialog.showAndWait().ifPresent(newName -> {
            if(newName == null || newName.isBlank()) return;
            FormationDAO.update(f.getId(), newName);
            comboFormation.getItems().setAll(FormationDAO.getAll());
            comboFormation.getSelectionModel().select(
                    comboFormation.getItems().stream()
                            .filter(form -> form.getId().equals(f.getId()))
                            .findFirst().orElse(null)
            );
            loadStudents();
        });
    }

    @FXML
    public void deleteFormation(){
        Formation f = comboFormation.getValue();
        if(f == null){
            alert("Sélectionner une formation !", Alert.AlertType.WARNING);
            return;
        }

        if(confirm("Supprimer la formation " + f.getName() + " ?")){
            FormationDAO.delete(f.getId());
            comboFormation.getItems().setAll(FormationDAO.getAll());
            tableStudent.getItems().clear();
        }
    }

    /* ============ OUTILS GÉNÉRIQUES ============ */

    // ouvre une fenêtre modale (add-student / edit-student)
    private void openWindow(String file,String title){
        try{
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/formation/student/atelierformationetudiant/" + file)
            );
            Stage st = new Stage();
            st.setScene(new Scene(loader.load()));
            st.setTitle(title);
            st.showAndWait();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    private boolean confirm(String msg){
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO);
        a.showAndWait();
        return a.getResult() == ButtonType.YES;
    }

    private void alert(String msg, Alert.AlertType type){
        Alert a = new Alert(type);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.show();
    }
}
