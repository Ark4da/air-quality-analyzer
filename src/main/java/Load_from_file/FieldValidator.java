package Load_from_file;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class FieldValidator {

    public static boolean allFieldsFilled(TextField edtNO2, TextField edtPM10, TextField edtO3, TextField edtT, TextField edtV, ComboBox<String> ComBO, ComboBox<String> ComBM) {
        return !edtNO2.getText().isEmpty() && !edtPM10.getText().isEmpty() && !edtO3.getText().isEmpty() &&
                !edtT.getText().isEmpty() && !edtV.getText().isEmpty() && ComBO.getValue() != null &&
                ComBM.getValue() != null;
    }
}
