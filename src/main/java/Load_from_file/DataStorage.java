package Load_from_file;

import javafx.collections.ObservableList;
import javafx.scene.control.ListView;

import java.io.*;

public class DataStorage {

    private static final String FILE_PATH = "average_aqi_temp.txt";

    public static void writeData(String data) throws IOException {
        System.out.println("Attempting to write data to file: " + FILE_PATH);
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("File does not exist, creating new file.");
            file.createNewFile();
        }
        BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
        int lineNumber = 0;
        String line;
        while ((line = reader.readLine()) != null) {
            lineNumber = Integer.parseInt(line.split(":")[0]);
        }
        reader.close();

        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true));
        writer.write((lineNumber + 1) + ":" + data);
        writer.newLine();
        writer.close();
        System.out.println("Data written to file successfully.");
    }

    public static void clearFile() throws IOException {
        System.out.println("Clearing file: " + FILE_PATH);
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, false));
        writer.write("");
        writer.close();
        System.out.println("File cleared successfully.");
    }

    public static void loadData(ListView<String> listView) throws IOException {
        System.out.println("Loading data from file: " + FILE_PATH);
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("File does not exist, skipping load.");
            return;
        }
        BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
        String line;
        while ((line = reader.readLine()) != null) {
            listView.getItems().add(line);
            System.out.println("Loaded line: " + line);
        }
        reader.close();
    }

    public static void filterData(ListView<String> listView, String filter) {
        ObservableList<String> items = listView.getItems();
        items.clear();
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                System.out.println("File does not exist, skipping load.");
                return;
            }
            BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH));
            String line;
            while ((line = reader.readLine()) != null) {
                if (filter.isEmpty() || line.startsWith(filter + ":")) {
                    items.add(line);
                    System.out.println("Loaded line: " + line);
                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
