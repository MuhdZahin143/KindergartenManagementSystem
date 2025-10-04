package com.example.kindergartenmanagementsystem;

import com.example.kindergartenmanagementsystem.model.Student;
import com.example.kindergartenmanagementsystem.service.StudentService;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class StudentController {

    @FXML private TableView<Student> tableStudents;
    @FXML private TableColumn<Student, Integer> colId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, LocalDate> colBirthDate;
    @FXML private TableColumn<Student, Integer> colAge;
    @FXML private TableColumn<Student, String> colAllergies;
    @FXML private TableColumn<Student, String> colAddress;
    
    @FXML private TextField txtName;
    @FXML private DatePicker dpBirthDate;
    @FXML private TextField txtAge;
    @FXML private TextArea taAddress;
    @FXML private TextField txtAllergies;
    @FXML private TextField txtSearch;

    @FXML private Button btnAdd;
    @FXML private Button btnUpdate;
    @FXML private Button btnDelete;
    @FXML private Button btnReset;
    @FXML private Button btnSearch;

    @FXML
    public void initialize() {
        // Setup table columns
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colBirthDate.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        colAge.setCellValueFactory(new PropertyValueFactory<>("age"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colAllergies.setCellValueFactory(new PropertyValueFactory<>("allergies"));

        // Load data from database
        loadData();

        // Add listener to birth date picker for auto-age calculation
        dpBirthDate.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                calculateAndSetAge(newValue);
            }
        });

        // Add listener for row selection
        tableStudents.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        setFormData(newValue);
                    }
                });
    }

    private void calculateAndSetAge(LocalDate birthDate) {
        int age = java.time.Period.between(birthDate, LocalDate.now()).getYears();
        txtAge.setText(String.valueOf(age));
    }

    private void loadData() {
        ObservableList<Student> students = StudentService.getAllStudents();
        tableStudents.setItems(students);
    }

    private void setFormData(Student student) {
        txtName.setText(student.getName());
        dpBirthDate.setValue(student.getBirthDate());
        txtAge.setText(String.valueOf(student.getAge()));
        taAddress.setText(student.getAddress());
        txtAllergies.setText(student.getAllergies());
    }

    private void clearForm() {
        txtName.clear();
        dpBirthDate.setValue(null);
        txtAge.clear();
        taAddress.clear();
        txtAllergies.clear();
        tableStudents.getSelectionModel().clearSelection();
    }

    private boolean validateForm() {
        if (txtName.getText().isEmpty()) {
            showAlert("Validation Error", "Please enter student name");
            return false;
        }
        if (dpBirthDate.getValue() == null) {
            showAlert("Validation Error", "Please select birth date");
            return false;
        }
        if (taAddress.getText().isEmpty()) {
            showAlert("Validation Error", "Please enter address");
            return false;
        }

        // Validate age range (4-6 years)
        int age = Integer.parseInt(txtAge.getText());
        if (age < 4 || age > 6) {
            showAlert("Validation Error", "Student age must be between 4-6 years old");
            return false;
        }

        return true;
    }

    @FXML
private void handleAdd() {
    System.out.println("=== ADD BUTTON CLICKED ==="); 
    
    if (!validateForm()) {
        System.out.println("Form validation failed"); 
        return;
    }

    try {
        System.out.println("Creating student object..."); 
        
        Student student = new Student(
            txtName.getText(),
            dpBirthDate.getValue(),
            taAddress.getText(),
            txtAllergies.getText()
        );

        System.out.println("Student object created: " + student.getName()); 
        
        if (StudentService.addStudent(student)) {
            System.out.println("Student added to database successfully"); 
            showAlert("Success", "Student added successfully!");
            loadData();
            clearForm();
        } else {
            System.out.println("Failed to add student to database"); 
            showAlert("Error", "Failed to add student");
        }
    } catch (Exception e) {
        System.out.println("Exception occurred: " + e.getMessage()); 
        e.printStackTrace(); 
        showAlert("Error", "Error adding student: " + e.getMessage());
    }
}

@FXML
private void handleUpdate() {
    Student selectedStudent = tableStudents.getSelectionModel().getSelectedItem();
    if (selectedStudent == null) {
        showAlert("Error", "Please select a student to update");
        return;
    }

    if (!validateForm()) return;

    try {
        // DEBUG: Show original data from TABLE
        System.out.println("=== DEBUG BEFORE UPDATE ===");
        System.out.println("DEBUG: Selected Student from Table - ID: " + selectedStudent.getId() + 
                          ", Name: " + selectedStudent.getName() + 
                          ", Age: " + selectedStudent.getAge());
        
        // DEBUG: Show form data
        System.out.println("DEBUG: Form Data - Name: " + txtName.getText() + 
                          ", Birth Date: " + dpBirthDate.getValue() + 
                          ", Age: " + txtAge.getText());
        
        // Update the student object
        selectedStudent.setName(txtName.getText());
        selectedStudent.setBirthDate(dpBirthDate.getValue());
        selectedStudent.setAddress(taAddress.getText());
        selectedStudent.setAllergies(txtAllergies.getText());
        
        // DEBUG: Show updated object
        System.out.println("DEBUG: Student Object AFTER update - ID: " + selectedStudent.getId() + 
                          ", Name: " + selectedStudent.getName() + 
                          ", Age: " + selectedStudent.getAge());

        // Call update service
        boolean updateResult = StudentService.updateStudent(selectedStudent);
        System.out.println("DEBUG: Update service returned: " + updateResult);
        
        if (updateResult) {
            showAlert("Success", "Student updated successfully!");
            loadData();
            clearForm();
        } else {
            showAlert("Error", "Failed to update student - Check console for details");
        }
    } catch (Exception e) {
        System.err.println("❌ Exception in handleUpdate: " + e.getMessage());
        e.printStackTrace();
        showAlert("Error", "Error updating student: " + e.getMessage());
    }
}    

@FXML
    private void handleDelete() {
        Student selectedStudent = tableStudents.getSelectionModel().getSelectedItem();
        if (selectedStudent == null) {
            showAlert("Error", "Please select a student to delete");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Confirm Delete");
        confirmAlert.setHeaderText("Delete Student");
        confirmAlert.setContentText("Are you sure you want to delete " + selectedStudent.getName() + "?");

        try {
            if (StudentService.deleteStudent(selectedStudent.getId())) {
                showAlert("Success", "Student deleted successfully!");
                loadData();
                clearForm();
            } else {
                showAlert("Error", "Failed to delete student");
            }
        } catch (Exception e) {
            showAlert("Error", "Error deleting student: " + e.getMessage());
        }
    }

    @FXML
    private void handleReset() {
        clearForm();
    }

    @FXML
    private void handleSearch() {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData(); // Show all if search is empty
        } else {
            ObservableList<Student> searchResults = StudentService.searchStudents(keyword);
            tableStudents.setItems(searchResults);
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}