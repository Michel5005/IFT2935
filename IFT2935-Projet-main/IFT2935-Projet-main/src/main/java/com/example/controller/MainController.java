package com.example.controller;

import com.example.dao.UtilisateurDAO;
import com.example.model.Utilisateur;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class MainController {
    @FXML
    private TextField champPseudo;

    @FXML
    private PasswordField champMdp;

    @FXML
    private Label labelError;

    private final UtilisateurDAO userDAO = new UtilisateurDAO();

    @FXML
    private void login() {
        String pseudo = champPseudo.getText();
        String mdp = champMdp.getText();

        Utilisateur u = userDAO.login(pseudo, mdp);

        if (u == null) {
            labelError.setText("Pseudo ou Mot de passe incorrect");
            return;
        }

        String role = userDAO.getRole(u.getIdUtil());

        switch (role) {
            case "annonceur" -> openAnnonceur(u.getIdUtil());
            case "acheteur" -> openAcheteur(u.getIdUtil());
            case "expert" -> openExpert(u.getIdUtil());
            default -> labelError.setText("Rôle non trouvée");
        }
    }

    private void openAnnonceur(int id) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/annonceur.fxml"));
            Parent root = loader.load();

            AnnonceurController controller = loader.getController();
            controller.setAnnonceur(id);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Espace Annonceur");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

     private void openAcheteur(int id) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/acheteur.fxml"));
            Parent root = loader.load();

            AcheteurController controller = loader.getController();
            controller.setAcheteur(id);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Espace Acheteur");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void openExpert(int id) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/expert.fxml"));
            Parent root = loader.load();

            ExpertController controller = loader.getController();
            controller.setExpert(id);

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Espace Expert");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openRequetesRunner() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/requetes.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("SQL Requêtes Runner");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
