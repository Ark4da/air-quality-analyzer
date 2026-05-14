package Write_in_file;

import java.io.Serializable;

public class DataObject implements Serializable {
    private static final long serialVersionUID = 8676368881418307020L;
    private double averageAQI;
    private double no2Level;
    private double pm10Level;
    private double o3Level;
    private double temperature;
    private double humidity;
    private String selectedRegion;
    private String selectedCity;
    private String timestamp;

    public DataObject(double averageAQI, double no2Level, double pm10Level, double o3Level,
                      double temperature, double humidity, String selectedRegion,
                      String selectedCity, String timestamp) {
        this.averageAQI = averageAQI;
        this.timestamp = timestamp;
        this.selectedCity = selectedCity;
        this.selectedRegion = selectedRegion;
        this.no2Level = no2Level;
        this.pm10Level = pm10Level;
        this.o3Level = o3Level;
        this.temperature = temperature;
        this.humidity = humidity;
    }


    @Override
    public String toString() {
        return "DataObject{" +
                "averageAQI=" + averageAQI +
                ", selectedRegion='" + selectedRegion + '\'' +
                ", selectedCity='" + selectedCity + '\'' +
                ", timestamp='" + timestamp + '\'' +
                ", no2Level=" + no2Level +
                ", pm10Level=" + pm10Level +
                ", o3Level=" + o3Level +
                ", temperature=" + temperature +
                ", humidity=" + humidity +
                '}';
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public double getAverageAQI() {
        return averageAQI;
    }

    public void setAverageAQI(double averageAQI) {
        this.averageAQI = averageAQI;
    }

    public String getSelectedRegion() {
        return selectedRegion;
    }

    public void setSelectedRegion(String selectedRegion) {
        this.selectedRegion = selectedRegion;
    }

    public String getSelectedCity() {
        return selectedCity;
    }

    public void setSelectedCity(String selectedCity) {
        this.selectedCity = selectedCity;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public double getHumidity() {
        return humidity;
    }

    public void setHumidity(double humidity) {
        this.humidity = humidity;
    }

    public double getNo2Level() {
        return no2Level;
    }

    public void setNo2Level(double no2Level) {
        this.no2Level = no2Level;
    }

    public double getPm10Level() {
        return pm10Level;
    }

    public void setPm10Level(double pm10Level) {
        this.pm10Level = pm10Level;
    }

    public double getO3Level() {
        return o3Level;
    }

    public void setO3Level(double o3Level) {
        this.o3Level = o3Level;
    }
}
