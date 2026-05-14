package Load_from_file;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class DataSaver {
    public static void saveDataToFile(Map<String, String[]> data, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Map.Entry<String, String[]> entry : data.entrySet()) {
                writer.write(entry.getKey() + ",");
                writer.write(String.join(",", entry.getValue()));
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
