package com.example.tp1.controller;

import com.example.tp1.model.entities.*;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;




public class MainController implements Initializable {

    public Button addStudentButton;
    @FXML private ComboBox<formation> formationComboBox;
    // The TableView is now parameterized with the helper class StudentDisplay
    @FXML private TableView<StudentDisplay> studentTableView;
    @FXML private TableColumn<StudentDisplay, String> idCol;
    @FXML private TableColumn<StudentDisplay, String> nameCol;
    @FXML private TableColumn<StudentDisplay, Double> moyenneCol;
    @FXML private TableColumn<StudentDisplay, Double> formationAvgCol;

    // Use your implemented DAO classes
    private formationIMP formationDAO = new formationIMP();
    private studentIMP studentDAO = new studentIMP();

    private ObservableList<formation> formationList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // 1. Initialize TableView columns
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        // Note: Assuming 'student' entity has a getter named 'moyenne' or 'getmoyenne'
        moyenneCol.setCellValueFactory(new PropertyValueFactory<>("moyenne"));
        // Maps to the helper class getter
        formationAvgCol.setCellValueFactory(new PropertyValueFactory<>("formationAverage"));

        // 2. Load all formations into the ComboBox
        loadFormations();
    }

    private void loadFormations() {
        try {
            List<formation> formations = formationDAO.getAll();
            formationList = FXCollections.observableArrayList(formations);
            formationComboBox.setItems(formationList);

            // Set the ComboBox to display the 'name' field of the Formation object
            formationComboBox.setCellFactory(lv -> new ListCell<formation>() {
                @Override
                protected void updateItem(formation item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(empty ? null : item.getName());
                }
            });
            formationComboBox.setButtonCell(formationComboBox.getCellFactory().call(null));

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur de base de données",
                    "Impossible de charger les formations : " + e.getMessage());
        }
    }

    @FXML
    private void handleFormationSelection() {
        formation selectedFormation = formationComboBox.getSelectionModel().getSelectedItem();
        if (selectedFormation != null) {
            loadStudentsForFormation(selectedFormation.getId());
        } else {
            studentTableView.getItems().clear();
        }
    }

    private void loadStudentsForFormation(String formationId) {
        try {
            // 1. Calculate the formation average first
            double avg = studentDAO.calculateFormationAverage(formationId);

            // 2. Get all students for the selected formation
            List<student> rawStudents = studentDAO.getStudentsByFormationId(formationId);

            // 3. Map raw students to the display model, adding the average to each
            ObservableList<StudentDisplay> displayList = FXCollections.observableArrayList();
            for (student s : rawStudents) {
                displayList.add(new StudentDisplay(s, avg));
                System.out.println(s.getMoyenne());
            }


            // 4. Update the TableView
            studentTableView.setItems(displayList);

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur de base de données",
                    "Impossible de charger les étudiants : " + e.getMessage());
        }
    }


    @FXML
    private void handleAddStudent() {
        try {
            // Check if formations were loaded before opening the dialog
            if (formationList == null || formationList.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Opération impossible", "Veuillez d'abord ajouter des formations dans la base de données.");
                return;
            }

            // 1. Load the FXML view for the Add/Edit dialog
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.example.tp1/addStudent.fxml"));
            Scene scene = new Scene(loader.load());

            // 2. Create the dialog Stage (modal window)
            Stage dialogStage = new Stage();
            dialogStage.setTitle("Ajouter un Étudiant");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(studentTableView.getScene().getWindow());

            dialogStage.setScene(scene);

            // 3. Pass data and context to the Controller
            AddStudentController controller = loader.getController();
            controller.setDialogStage(dialogStage);

            // Pass the list of formations to populate the ComboBox in the dialog
            controller.setFormations(formationList);

            // 4. Show the dialog and wait until the user closes it
            dialogStage.showAndWait();

            // 5. Refresh the list (in case a new student was added)
            handleFormationSelection();

        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur d'Ouverture", "Impossible d'ouvrir la fenêtre d'ajout : " + e.getMessage());
            e.printStackTrace();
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