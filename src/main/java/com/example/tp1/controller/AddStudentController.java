package com.example.tp1.controller;

import com.example.tp1.model.entities.formation; // Your Formation entity class
import com.example.tp1.model.entities.student;   // Your Student entity class
import com.example.tp1.model.entities.studentIMP; // Your DAO implementation
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

public class AddStudentController {

    // FXML elements mapped from AddStudentView.fxml
    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField moyenneField;
    @FXML private ComboBox<formation> formationComboBox;
    @FXML private Label titleLabel; // Not strictly necessary, but good for context

    private studentIMP studentDAO = new studentIMP();
    private Stage dialogStage;

    // Optional: Used if you implement editing functionality later
    // private student studentToEdit;

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    /**
     * Called by MainController to pass the list of formations for the ComboBox.
     */
    public void setFormations(List<formation> formations) {
        formationComboBox.getItems().addAll(formations);

        // Configuration to display the 'name' field of the Formation object in the ComboBox
        formationComboBox.setCellFactory(lv -> new ListCell<formation>() {
            @Override
            protected void updateItem(formation item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty ? null : item.getName());
            }
        });
        formationComboBox.setButtonCell(formationComboBox.getCellFactory().call(null));
    }

    /**
     * Handles the 'Sauvegarder' (Save) button action.
     */
    @FXML
    private void handleSave() {
        if (isInputValid()) {
            try {
                String id = idField.getText();
                String name = nameField.getText();
                // We use Double.parseDouble since your student entity uses 'Double' for moyenne
                double moyenne = Double.parseDouble(moyenneField.getText());
                formation selectedFormation = formationComboBox.getSelectionModel().getSelectedItem();

                // Create new Student object
                student newStudent = new student(
                        id,
                        name,
                        moyenne,
                        selectedFormation.getId()
                );

                // Call the DAO method to persist the student
                studentDAO.create(newStudent);

                showAlert(Alert.AlertType.INFORMATION, "Succès", "Étudiant ajouté avec succès!");
                dialogStage.close();

            } catch (NumberFormatException e) {
                // Should not happen if isInputValid() passed, but good for safety
                showAlert(Alert.AlertType.ERROR, "Erreur de format", "Veuillez vérifier le format numérique de la moyenne.");
            } catch (SQLException e) {
                showAlert(Alert.AlertType.ERROR, "Erreur BD", "Erreur lors de l'enregistrement: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    /**
     * Handles the 'Annuler' (Cancel) button action.
     */
    @FXML
    private void handleCancel() {
        dialogStage.close();
    }

    /**
     * Validates user input before saving.
     */
    private boolean isInputValid() {
        String errorMessage = "";

        // 1. Check for empty required fields
        if (idField.getText() == null || idField.getText().trim().isEmpty()) {
            errorMessage += "Code Étudiant (ID) requis!\n";
        }
        if (nameField.getText() == null || nameField.getText().trim().isEmpty()) {
            errorMessage += "Nom de l'étudiant requis!\n";
        }
        if (formationComboBox.getSelectionModel().getSelectedItem() == null) {
            errorMessage += "Veuillez sélectionner une formation!\n";
        }

        // 2. Check Moyenne validation (Numeric and range 0-20)
        String moyenneText = moyenneField.getText();
        if (moyenneText == null || moyenneText.trim().isEmpty()) {
            errorMessage += "Moyenne requise!\n";
        } else {
            try {
                double moyenne = Double.parseDouble(moyenneText.replace(',', '.')); // Handle comma as decimal separator
                if (moyenne < 0 || moyenne > 20) {
                    errorMessage += "La moyenne doit être comprise entre 0 et 20.\n";
                }
            } catch (NumberFormatException e) {
                errorMessage += "La moyenne doit être un nombre valide.\n";
            }
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            showAlert(Alert.AlertType.WARNING, "Champs Invalides", errorMessage);
            return false;
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}