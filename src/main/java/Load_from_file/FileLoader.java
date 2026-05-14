package Load_from_file;

import Model.DataModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileLoader {

    private TableView<DataModel> StrGrdA;

    public FileLoader(TableView<DataModel> strGrdA) {
        this.StrGrdA = strGrdA;
    }

    public void loadDataFromFile(String filename) {
        ObservableList<DataModel> data = FXCollections.observableArrayList();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                DataModel dataModel = parseDataLine(line);
                if (dataModel != null) {
                    data.add(dataModel);
                }
            }

            StrGrdA.setItems(data);
            System.out.println(data);
        } catch (IOException e) {
            e.printStackTrace();
            showErrorAlert("Error while loading data from a file.");
        }
    }

    private DataModel parseDataLine(String line) {
        String[] parts = line.split(",");

        try {
            double averageAQI = Double.parseDouble(parts[1]);
            double no2Level = Double.parseDouble(parts[2]);
            double pm10Level = Double.parseDouble(parts[3]);
            double o3Level = Double.parseDouble(parts[4]);
            double temperature = Double.parseDouble(parts[5]);
            double humidity = Double.parseDouble(parts[6]);
            String selectedRegion = parts[7];
            String selectedCity = parts[8];
            String timestamp = parts[0];

            return new DataModel(averageAQI, no2Level, pm10Level, o3Level, temperature, humidity,
                    selectedRegion, selectedCity, timestamp);
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
            showErrorAlert("Error parsing data from the file.");
            return null;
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
