package Load_from_file;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;

public class loadListBoxData {
    private final ListView<String> listBox;
    private final ObservableList<String> data;
    private final Path filePath;

    public loadListBoxData(ListView<String> listBox, String filename) {
        this.listBox = listBox;
        this.data = FXCollections.observableArrayList();
        this.filePath = Paths.get(filename);
    }

    public void loadInitialData() {
        Platform.runLater(() -> {
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath.toFile()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length > 0) {
                        listBox.getItems().add(0, parts[0]);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                showErrorAlert("Error while loading data from a file.");
            }
        });
    }

    private void showErrorAlert(String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Помилка");
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}
