package com.formation.student.atelierformationetudiant.controller;

import com.formation.student.atelierformationetudiant.dao.FormationDAO;
import com.formation.student.atelierformationetudiant.dao.StudentDAO;
import com.formation.student.atelierformationetudiant.model.Formation;
import com.formation.student.atelierformationetudiant.model.Student;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddStudentController {

    @FXML private TextField txtId;
    @FXML private TextField txtName;
    @FXML private TextField txtMoy;
    @FXML private ComboBox<Formation> comboFormationAdd;

    @FXML
    public void initialize() {
        comboFormationAdd.getItems().setAll(FormationDAO.getAll()); // Charger les formations
    }

    @FXML
    public void saveStudent() {
        try {
            String id = txtId.getText().trim();
            String name = txtName.getText().trim();
            String moyStr = txtMoy.getText().trim();
            Formation formation = comboFormationAdd.getValue();

            // ------------------- Vérifications obligatoires -------------------
            if (id.isEmpty() || name.isEmpty() || moyStr.isEmpty() || formation == null) {
                alert(Alert.AlertType.WARNING,"Champs manquants","Veuillez remplir tous les champs !");
                return;
            }

            float moy = Float.parseFloat(moyStr);

            // ------------------- Vérification moyenne 0 -> 20 -------------------
            if (moy < 0 || moy > 20) {
                alert(Alert.AlertType.ERROR,"Moyenne invalide","La moyenne doit être comprise entre 0 et 20 !");
                return;
            }

            // ----------------------- Ajout étudiant -----------------------
            boolean ok = StudentDAO.addStudent(
                    new Student(id,name,moy,formation.getId(),0)
            );

            if (!ok) { // ID existe déjà
                alert(Alert.AlertType.ERROR,"ID déjà existant",
                        "Un étudiant avec l’ID " + id + " existe déjà.\nVeuillez saisir un autre identifiant.");
                return;
            }

            alert(Alert.AlertType.INFORMATION,"Succès","Étudiant ajouté avec succès ✔");

            ((Stage) txtId.getScene().getWindow()).close(); // Fermer la fenêtre

        } catch (NumberFormatException e) {
            alert(Alert.AlertType.ERROR,"Format invalide","Veuillez entrer une moyenne numérique valide !");
        }
        catch (Exception e) {
            e.printStackTrace();
            alert(Alert.AlertType.ERROR,"Erreur","Une erreur est survenue lors de l’ajout.");
        }
    }

    // 🔔 Méthode utilitaire pour afficher une alerte
    private void alert(Alert.AlertType type,String title,String msg){
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
