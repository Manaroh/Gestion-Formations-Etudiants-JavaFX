package com.formation.student.atelierformationetudiant;

import com.formation.student.atelierformationetudiant.util.DBConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {

        // 🔥 TEST CONNEXION ICI
        DBConnection.getInstance().getConnection();  // affichera 'Connexion réussie' si tout est bon

        FXMLLoader fxml = new FXMLLoader(getClass().getResource("main.fxml"));
        Scene scene = new Scene(fxml.load());
        stage.setTitle("Gestion Formation Etudiant");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();  // lance start()
    }
}
