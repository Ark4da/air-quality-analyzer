package Write_in_file;

import javafx.scene.control.TextField;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class Write_in_file {

    public double getValueFromTextField(TextField textField) throws NumberFormatException {
        String input = textField.getText();
        if (input.isEmpty()) {
            throw new NumberFormatException("Empty row");
        } else {
            return Double.parseDouble(input);
        }
    }

    public void writeAverageAQIToFile(double averageAQI, double no2Level, double pm10Level, double o3Level,
                                      double temperature, double humidity, String selectedRegion, String selectedCity) {
        new Thread(() -> {
            try {
                String filename = "average_aqi.txt";
                FileWriter writer = new FileWriter(filename, true);

                String currentDate = LocalDate.now().toString();

                writer.write(currentDate + "," + averageAQI + "," + no2Level + "," + pm10Level + "," + o3Level + ","
                        + temperature + "," + humidity + "," + selectedRegion + "," + selectedCity + "\n");

                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
