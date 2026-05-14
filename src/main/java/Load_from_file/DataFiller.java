package Load_from_file;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.Map;

public class DataFiller {

    private Map<String, String[]> tempDataStorage;

    public DataFiller(Map<String, String[]> tempDataStorage) {
        this.tempDataStorage = tempDataStorage;
    }

    public void fillFieldsWithData(String selectedDate, TextField edtT, TextField edtV, TextField edtNO2, TextField edtPM10, TextField edtO3, Label lblO, Label lblM) {
        String[] data = tempDataStorage.get(selectedDate);
        if (data != null) {
            edtT.setText(data[5].trim());
            edtV.setText(data[6].trim());
            edtNO2.setText(data[2].trim());
            edtPM10.setText(data[3].trim());
            edtO3.setText(data[4].trim());
            lblO.setText(data[7].trim());
            lblM.setText(data[8].trim());
        }
    }
}
