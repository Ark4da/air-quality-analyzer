package Model;

import javafx.beans.property.*;

    public class DataModel {
        private final DoubleProperty averageAQI;
        private final DoubleProperty no2Level;
        private final DoubleProperty pm10Level;
        private final DoubleProperty o3Level;
        private final DoubleProperty temperature;
        private final DoubleProperty humidity;
        private final StringProperty selectedRegion;
        private final StringProperty selectedCity;
        private final StringProperty timestamp;

        public DataModel(double averageAQI, double no2Level, double pm10Level, double o3Level, double temperature, double humidity, String selectedRegion, String selectedCity, String timestamp) {
            this.averageAQI = new SimpleDoubleProperty(averageAQI);
            this.no2Level = new SimpleDoubleProperty(no2Level);
            this.pm10Level = new SimpleDoubleProperty(pm10Level);
            this.o3Level = new SimpleDoubleProperty(o3Level);
            this.temperature = new SimpleDoubleProperty(temperature);
            this.humidity = new SimpleDoubleProperty(humidity);
            this.selectedRegion = new SimpleStringProperty(selectedRegion);
            this.selectedCity = new SimpleStringProperty(selectedCity);
            this.timestamp = new SimpleStringProperty(timestamp);
        }


    public String getTimestamp() {
        return timestamp.get();
    }

    public double getAverageAQI() {
        return averageAQI.get();
    }

    public String getSelectedRegion() {
        return selectedRegion.get();
    }

    public String getSelectedCity() {
        return selectedCity.get();
    }

    public double getTemperature() {
        return temperature.get();
    }

    public double getHumidity() {
        return humidity.get();
    }

    public double getNo2Level() {
        return no2Level.get();
    }

    public double getPm10Level() {
        return pm10Level.get();
    }

    public double getO3Level() {
        return o3Level.get();
    }
    public DoubleProperty averageAQIProperty() {
        return averageAQI;
    }

    public DoubleProperty no2LevelProperty() {
        return no2Level;
    }

    public DoubleProperty pm10LevelProperty() {
        return pm10Level;
    }

    public DoubleProperty o3LevelProperty() {
        return o3Level;
    }

    public DoubleProperty temperatureProperty() {
        return temperature;
    }

    public DoubleProperty humidityProperty() {
        return humidity;
    }

    public StringProperty selectedRegionProperty() {
        return selectedRegion;
    }

    public StringProperty selectedCityProperty() {
        return selectedCity;
    }

    public StringProperty timestampProperty() {
        return timestamp;
    }
}
