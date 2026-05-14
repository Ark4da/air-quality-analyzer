package com.example.rozrahunok_yakosti_povitra;

import Load_from_file.DataStorage;
import Write_in_file.Write_in_file;
import Calculate.AirQualityCalculator;
import Load_from_file.DataFiller;
import Load_from_file.FieldValidator;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import ComboBoxUpdate.ComboBoxUpdate;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

public class AirQualityAnalyzerController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private MenuItem btnS;

    @FXML
    private URL location;

    @FXML
    private MenuItem btnG;

    @FXML
    private Label lblO;

    @FXML
    private Label lblM;

    @FXML
    private TextField edtNO2;

    @FXML
    private TextField edtPM10;

    @FXML
    private Button btnCalculate;

    @FXML
    private TextField edtO3;

    @FXML
    private MenuItem btnPP;
    @FXML
    private MenuItem btnIK;
    @FXML
    private MenuItem btnE1;
    @FXML
    private TextField edtT;

    @FXML
    private TextField edtV;

    @FXML
    public ListView<String> ListBoxM;

    @FXML
    private ComboBox<String> ComBO;

    @FXML
    public ComboBox<String> ComBM;

    private Map<String, String[]> tempDataStorage = new HashMap<>();
    private DataFiller dataFiller;

    @FXML
    void initialize() {
        dataFiller = new DataFiller(tempDataStorage);

        ComboBoxUpdate comboBoxUpdater = new ComboBoxUpdate(ComBM);

        btnCalculate.setOnAction(this::handleBtnCalculate);
        btnIK.setOnAction(event -> handleBtnIK());
        btnE1.setOnAction(event -> handleBtnE1());
        btnPP.setOnAction(event -> handleBtnPP());
        btnG.setOnAction(event -> handleBtnG());
        btnS.setOnAction(event -> handleBtnS());
        ComBO.setItems(FXCollections.observableArrayList(
                "Vinnytsia region", "Volyn region", "Dnipropetrovsk region",
                "Donetsk region", "Zhytomyr region", "Zakarpattia region",
                "Zaporizhzhia region", "Ivano-Frankivsk region", "Kyiv region",
                "Kirovohrad region", "Luhansk region", "Lviv region",
                "Mykolaiv region", "Odesa region", "Odesa region",
                "Poltava region", "Rivne region", "Sumy region",
                "Ternopil region", "Kharkiv region", "Kharkiv region",
                "Kherson region", "Khmelnytskyi region", "Cherkasy region",
                "Chernivtsi region", "Chernihiv region"));
        ComBO.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            comboBoxUpdater.updateSecondComboBox(newValue);
        });

        ListBoxM.setOnMouseClicked(event -> handleDateSelected());

        try {
            DataStorage.clearFile();
            DataStorage.loadData(ListBoxM);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleDateSelected() {
        String selectedItem = ListBoxM.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            String selectedDate = selectedItem.split(":")[0].trim();
            dataFiller.fillFieldsWithData(selectedDate, edtT, edtV, edtNO2, edtPM10, edtO3, lblO, lblM);
        }
    }

    @FXML
    private void handleBtnG() {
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
    private void handleBtnE1() {
        Platform.exit();
    }

    @FXML
    private void handleBtnIK() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("User Guide");
        alert.setHeaderText(null);
        alert.setContentText(
                "Program description\n\n" +
                        "The \"Air Quality Analysis\" program allows users to enter air quality data for different regions and cities and view the archive of records.\n\n" +
                        "Main windows\n" +
                        "- Main window: Air quality analysis\n" +
                        "- Archive window\n\n" +
                        "How to use:\n" +
                        "1. Select a region from the dropdown list.\n" +
                        "2. Select a city.\n" +
                        "3. Enter temperature.\n" +
                        "4. Enter humidity.\n" +
                        "5. Enter NO2 level.\n" +
                        "6. Enter PM10 level.\n" +
                        "7. Enter O3 level.\n" +
                        "8. Click \"Calculate air quality\" to get results.\n\n" +
                        "Archive window:\n" +
                        "- View all records in a table.\n" +
                        "- Filter by region.\n" +
                        "- Filter by time.\n\n" +
                        "Additional features:\n" +
                        "- Graphs\n" +
                        "- Print\n" +
                        "- About program\n\n" +
                        "This guide helps you use the Air Quality Analysis program effectively."
        );
        alert.showAndWait();
    }

    @FXML
    private void handleBtnS() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("RYP2.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 1420, 670);
            Stage newStage = new Stage();
            newStage.setScene(scene);
            newStage.setTitle("Archive");
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleBtnCalculate(ActionEvent event) {
        if (FieldValidator.allFieldsFilled(edtNO2, edtPM10, edtO3, edtT, edtV, ComBO, ComBM)) {
            try {
                Write_in_file writer = new Write_in_file();
                double no2Level = writer.getValueFromTextField(edtNO2);
                double pm10Level = writer.getValueFromTextField(edtPM10);
                double o3Level = writer.getValueFromTextField(edtO3);
                double temperature = writer.getValueFromTextField(edtT);
                double humidity = writer.getValueFromTextField(edtV);

                String selectedRegion = ComBO.getValue();
                String selectedCity = ComBM.getValue();

                AirQualityCalculator calculator = new AirQualityCalculator();
                double averageAQI = calculator.calculateAverageAQI(no2Level, pm10Level, o3Level, temperature, humidity);
                String airQuality = calculator.evaluateAirQuality(averageAQI);

                String currentDate = LocalDate.now().toString();
                String listBoxEntry = currentDate + ": " + airQuality + " (AQI: " + averageAQI + ")";
                ListBoxM.getItems().add(0, listBoxEntry);

                writer.writeAverageAQIToFile(averageAQI, no2Level, pm10Level, o3Level, temperature, humidity, selectedRegion, selectedCity);

                tempDataStorage.put(currentDate, new String[]{
                        currentDate, String.valueOf(averageAQI), String.valueOf(no2Level), String.valueOf(pm10Level),
                        String.valueOf(o3Level), String.valueOf(temperature), String.valueOf(humidity), selectedRegion, selectedCity
                });

                String dataEntry = currentDate + ":" + averageAQI + ":" + no2Level + ":" + pm10Level + ":" + o3Level + ":" + temperature + ":" + humidity + ":" + selectedRegion + ":" + selectedCity;
                DataStorage.writeData(dataEntry);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Calculation result");
                alert.setHeaderText(null);
                alert.setContentText("Average AQI: " + averageAQI + "\n" +
                        "Air quality: " + airQuality);
                alert.showAndWait();
            } catch (NumberFormatException | IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Please enter valid numeric values in all fields.");
                alert.showAndWait();
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Please fill in all fields.");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleBtnPP() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText("This program was created to calculate air quality.\n" +
                "Created by student group IPZ-21 Kovalenko Mykyta.");
        alert.showAndWait();
    }
}
