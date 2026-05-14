package com.example.rozrahunok_yakosti_povitra;

import javafx.fxml.FXML;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ChartController {
    @FXML
    private LineChart<String, Number> lineChart;

    @FXML
    private CategoryAxis xAxis;

    @FXML
    private NumberAxis yAxis;

    @FXML
    private void initialize() {
        if (lineChart == null) {
            System.out.println("lineChart is not initialized");
        }
        if (yAxis == null) {
            System.out.println("yAxis is null");
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("average_aqi.txt"))) {
            String line;
            XYChart.Series<String, Number> series = new XYChart.Series<>();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String date = parts[0];
                Number aqi = Double.parseDouble(parts[1]);
                series.getData().add(new XYChart.Data<>(date, aqi));
            }

            lineChart.getData().add(series);
        } catch (IOException e) {
            e.printStackTrace();
        }

        yAxis.setLabel("AQI");
    }
}
