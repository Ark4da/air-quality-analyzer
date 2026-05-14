package Calculate;

public class AirQualityCalculator {

    // Method for calculating average AQI for all four pollutants
    public double calculateAverageAQI(double no2Level, double pm10Level, double o3Level, double temperature, double humidity) {
        double no2AQI = calculateAQI(no2Level);
        double pm10AQI = calculateAQI(pm10Level);
        double o3AQI = calculateAQI(o3Level);
        double tempAQI = calculateTemperatureAQI(temperature);
        double humidityAQI = calculateHumidityAQI(humidity);

        return (no2AQI + pm10AQI + o3AQI + tempAQI + humidityAQI) / 5.0;
    }

    // Method for calculating AQI for a specific pollutant
    private double calculateAQI(double level) {
        double[] cLow = {0, 51, 101, 151, 201, 301};
        double[] cHigh = {50, 100, 150, 200, 300, 500};
        double[] iLow = {0, 51, 101, 151, 201, 301};
        double[] iHigh = {50, 100, 150, 200, 300, 500};

        int i = 0;
        while (i < cLow.length && level > cHigh[i])
            i++;

        if (i == cLow.length)
            i--;

        if (i == 0 || level > cHigh[cHigh.length - 1])
            return iHigh[i];

        double aqi = ((iHigh[i] - iLow[i]) / (cHigh[i] - cLow[i])) * (level - cLow[i]) + iLow[i];
        return aqi;
    }

    // Method for calculating AQI for temperature
    private double calculateTemperatureAQI(double temperature) {
        if (temperature <= 50) {
            return (temperature / 50) * 50;
        } else if (temperature <= 100) {
            return 50 + ((temperature - 50) / 50) * 50;
        } else if (temperature <= 150) {
            return 100 + ((temperature - 100) / 50) * 50;
        } else if (temperature <= 200) {
            return 150 + ((temperature - 150) / 50) * 50;
        } else if (temperature <= 300) {
            return 200 + ((temperature - 200) / 100) * 100;
        } else {
            return 300;
        }
    }

    // Method for calculating AQI for humidity
    private double calculateHumidityAQI(double humidity) {
        if (humidity <= 40) {
            return (humidity / 40) * 50;
        } else if (humidity <= 80) {
            return 50 + ((humidity - 40) / 40) * 50;
        } else {
            return 100 + ((humidity - 80) / 20) * 50;
        }
    }

    // Method for obtaining air quality rating based on AQI
    public String evaluateAirQuality(double aqi) {
        if (aqi <= 50) {
            return "Very Good";
        } else if (aqi <= 100) {
            return "Good";
        } else if (aqi <= 150) {
            return "Satisfactory";
        } else if (aqi <= 200) {
            return "Poor";
        } else {
            return "Very Poor";
        }
    }
}
