package com.example.rozrahunok_yakosti_povitra;

import Model.DataModel;
import ToPdf.PDFGenerator;
import Load_from_file.FileLoader;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class StorageController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private MenuItem btnG1;

    @FXML
    private TextField searchTextField;

    @FXML
    private TextField searchTextField2;

    @FXML
    private TextField searchTextField3;

    @FXML
    private Button btnPo;

    @FXML
    private MenuItem btnPP1;

    @FXML
    private TableView<DataModel> StrGrdA;

    @FXML
    private MenuItem BtnDr;

    @FXML
    private TableColumn<DataModel, String> timestampColumn;

    @FXML
    private TableColumn<DataModel, Double> averageAQIColumn;
    @FXML
    private TableColumn<DataModel, String> selectedRegionColumn;

    @FXML
    private TableColumn<DataModel, String> selectedCityColumn;

    @FXML
    private TableColumn<DataModel, Double> temperatureColumn;

    @FXML
    private TableColumn<DataModel, Double> humidityColumn;

    @FXML
    private TableColumn<DataModel, Double> no2LevelColumn;

    @FXML
    private TableColumn<DataModel, Double> pm10LevelColumn;

    @FXML
    private TableColumn<DataModel, Double> o3LevelColumn;


    private FilteredList<DataModel> filteredData;

    private PDFGenerator pdfGenerator = new PDFGenerator();

    private Stage primaryStage;

    @FXML
    private MenuItem btnAQI;
    @FXML
    private MenuItem btnE;



    @FXML
    void initialize() {
        btnPP1.setOnAction(event -> handleBtnPP1());
        btnE.setOnAction(event -> handleBtnE());
        btnG1.setOnAction(event -> handleBtnG1());
        btnAQI.setOnAction(event -> handelBtnAQI());
        BtnDr.setOnAction(this::handleBtnDr);

        averageAQIColumn.setCellValueFactory(cellData -> cellData.getValue().averageAQIProperty().asObject());
        no2LevelColumn.setCellValueFactory(cellData -> cellData.getValue().no2LevelProperty().asObject());
        pm10LevelColumn.setCellValueFactory(cellData -> cellData.getValue().pm10LevelProperty().asObject());
        o3LevelColumn.setCellValueFactory(cellData -> cellData.getValue().o3LevelProperty().asObject());
        temperatureColumn.setCellValueFactory(cellData -> cellData.getValue().temperatureProperty().asObject());
        humidityColumn.setCellValueFactory(cellData -> cellData.getValue().humidityProperty().asObject());
        selectedRegionColumn.setCellValueFactory(cellData -> cellData.getValue().selectedRegionProperty());
        selectedCityColumn.setCellValueFactory(cellData -> cellData.getValue().selectedCityProperty());
        timestampColumn.setCellValueFactory(cellData -> cellData.getValue().timestampProperty());

        FileLoader fileLoader = new FileLoader(StrGrdA);
        fileLoader.loadDataFromFile("average_aqi.txt");

        filteredData = new FilteredList<>(StrGrdA.getItems(), p -> true);

        SortedList<DataModel> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(StrGrdA.comparatorProperty());
        StrGrdA.setItems(sortedData);

        searchTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(dataModel -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return dataModel.getSelectedCity().toLowerCase().contains(lowerCaseFilter);
            });
        });

        searchTextField2.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(dataModel -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return dataModel.getSelectedRegion().toLowerCase().contains(lowerCaseFilter);
            });
        });

        searchTextField3.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(dataModel -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                return dataModel.getTimestamp().toLowerCase().contains(lowerCaseFilter);
            });
        });

    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private void handleBtnDr(ActionEvent event) {
        DataModel selectedData = StrGrdA.getSelectionModel().getSelectedItem();
        if (selectedData == null) {
            showErrorAlert("Please select a row to print.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save PDF file");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf")
        );

        File file = fileChooser.showSaveDialog(primaryStage);
        if (file != null) {
            try {
                pdfGenerator.generatePDF(file.getAbsolutePath(), selectedData);
            } catch (Exception e) {
                e.printStackTrace();
                showErrorAlert("Error while generating PDF file.");
            }
        }
    }


    @FXML
    void handleBtnG1() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("RYP1.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Graph");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleBtnE() {
        Platform.exit();
    }

    @FXML
    void handleBtnPP1() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Message");
        alert.setHeaderText(null);
        alert.setContentText("This program was created to calculate air quality. Created by student group IPZ-21 Kovalenko Mykyta");
        alert.showAndWait();
    }

    @FXML
    void handelBtnAQI() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("RYP.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Air Quality Analysis");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
