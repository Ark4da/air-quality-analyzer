    package ComboBoxUpdate;

    import javafx.scene.control.ComboBox;

    public class ComboBoxUpdate {

        private ComboBox<String> ComBM;

        public ComboBoxUpdate(ComboBox<String> ComBM) {
            this.ComBM = ComBM;
        }

        public void updateSecondComboBox(String selectedValue) {
            ComBM.getItems().clear();

            if (selectedValue.equals("Vinnytsia region")) {
                ComBM.getItems().addAll("Vinnytsia city", "Khmilnyk city");
            } else if (selectedValue.equals("Volyn region")) {
                ComBM.getItems().addAll("Lutsk city", "Novovolynsk city");
            } else if (selectedValue.equals("Dnipropetrovsk region")) {
                ComBM.getItems().addAll("Dnipro city", "Kryvyi Rih city");
            } else if (selectedValue.equals("Donetsk region")) {
                ComBM.getItems().addAll("Donetsk city", "Mariupol city");
            } else if (selectedValue.equals("Zhytomyr region")) {
                ComBM.getItems().addAll("Zhytomyr city", "Berdychiv city");
            } else if (selectedValue.equals("Zakarpattia region")) {
                ComBM.getItems().addAll("Uzhhorod city", "Mukachevo city");
            } else if (selectedValue.equals("Zaporizhzhia region")) {
                ComBM.getItems().addAll("Zaporizhzhia city", "Melitopol city");
            } else if (selectedValue.equals("Ivano-Frankivsk region")) {
                ComBM.getItems().addAll("Ivano-Frankivsk city", "Kolomyia city");
            } else if (selectedValue.equals("Kyiv region")) {
                ComBM.getItems().addAll("Kyiv city", "Boryspil city");
            } else if (selectedValue.equals("Kirovohrad region")) {
                ComBM.getItems().addAll("Kropyvnytskyi city", "Oleksandriia city");
            } else if (selectedValue.equals("Luhansk region")) {
                ComBM.getItems().addAll("Luhansk city", "Sievierodonetsk city");
            } else if (selectedValue.equals("Lviv region")) {
                ComBM.getItems().addAll("Lviv city", "Lutsk city");
            } else if (selectedValue.equals("Mykolaiv region")) {
                ComBM.getItems().addAll("Mykolaiv city", "Pervomaisk city");
            } else if (selectedValue.equals("Odesa region")) {
                ComBM.getItems().addAll("Odesa city", "Berezivka city");
            } else if (selectedValue.equals("Poltava region")) {
                ComBM.getItems().addAll("Poltava city", "Myrhorod city");
            } else if (selectedValue.equals("Rivne region")) {
                ComBM.getItems().addAll("Rivne city", "Dubno city");
            } else if (selectedValue.equals("Sumy region")) {
                ComBM.getItems().addAll("Sumy city", "Konotop city");
            } else if (selectedValue.equals("Ternopil region")) {
                ComBM.getItems().addAll("Ternopil city", "Chortkiv city");
            } else if (selectedValue.equals("Kharkiv region")) {
                ComBM.getItems().addAll("Kharkiv city", "Kharkiv city");
            } else if (selectedValue.equals("Kherson region")) {
                ComBM.getItems().addAll("Kherson city", "Nova Kakhovka city");
            } else if (selectedValue.equals("Khmelnytskyi region")) {
                ComBM.getItems().addAll("Khmelnytskyi city", "Kamianets-Podilskyi city");
            } else if (selectedValue.equals("Cherkasy region")) {
                ComBM.getItems().addAll("Cherkasy city", "Uman city");
            } else if (selectedValue.equals("Chernivtsi region")) {
                ComBM.getItems().addAll("Chernivtsi city", "Chernivtsi city");
            } else if (selectedValue.equals("Chernihiv region")) {
                ComBM.getItems().addAll("Chernihiv city", "Nizhyn city");
            }
        }
    }
