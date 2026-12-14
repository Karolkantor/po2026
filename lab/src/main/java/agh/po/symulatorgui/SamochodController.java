package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import agh.po.symulator.SprzegloException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController {
    private static final int KROK_OBROTOW = 500;

    // Panel: Samochód
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField carStateTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // Panel: Skrzynia Biegów
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // Panel: Silnik
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    // Panel: Sprzęgło
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    // Górny pasek i mapa
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button addCarButton;
    @FXML private Button deleteCarButton;
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;

    private final ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private Samochod samochod;

    @FXML
    public void initialize() {
        samochody.add(new Samochod(
                "KR 12345", "Skoda Octavia", 200.0,
                new Silnik("Silnik 1.8 TSI", 130.0, 9500.0, 6500),
                new SkrzyniaBiegow("Skrzynia 5-biegowa", 52.0, 4500.0,
                        new Sprzeglo("Sprzęgło Sachs", 8.5, 1200.0)),
                new Pozycja(0, 0)
        ));
        samochody.add(new Samochod(
                "KR 67890", "Audi A4", 230.0,
                new Silnik("Silnik 2.0 TFSI", 145.0, 14000.0, 7000),
                new SkrzyniaBiegow("Skrzynia sportowa", 58.0, 6200.0,
                        new Sprzeglo("Sprzęgło LuK", 9.0, 1500.0)),
                new Pozycja(90, 50)
        ));
        samochody.add(new Samochod(
                "KR 54321", "Fiat Panda", 160.0,
                new Silnik("Silnik 1.2 Fire", 95.0, 5500.0, 6000),
                new SkrzyniaBiegow("Skrzynia miejska", 45.0, 3200.0,
                        new Sprzeglo("Sprzęgło Valeo", 7.5, 850.0)),
                new Pozycja(180, 110)
        ));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();
    }

    @FXML
    private void onStartButton() {
        if (samochod == null) {
            return;
        }
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) {
            return;
        }
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onGearUpButton() {
        if (samochod == null) {
            return;
        }
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (SprzegloException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) {
            return;
        }
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (SprzegloException e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onGasUpButton() {
        if (samochod == null) {
            return;
        }
        samochod.przyspiesz(KROK_OBROTOW);
        refresh();
    }

    @FXML
    private void onGasDownButton() {
        if (samochod == null) {
            return;
        }
        samochod.zwolnij(KROK_OBROTOW);
        refresh();
    }

    @FXML
    private void onClutchPressButton() {
        if (samochod == null) {
            return;
        }
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onClutchReleaseButton() {
        if (samochod == null) {
            return;
        }
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    @FXML
    private void onDeleteCarButton() {
        if (samochod == null) {
            return;
        }
        samochody.remove(samochod);
        if (!samochody.isEmpty()) {
            carComboBox.getSelectionModel().selectFirst();
            samochod = carComboBox.getSelectionModel().getSelectedItem();
        } else {
            carComboBox.getSelectionModel().clearSelection();
            samochod = null;
        }
        refresh();
    }

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            carImageView.setVisible(false);
            return;
        }

        carImageView.setVisible(true);

        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNrRejest());
        weightTextField.setText(String.valueOf(samochod.getWaga()));
        double predkosc = Math.round(samochod.getAktPredkosc() * 10.0) / 10.0;
        speedTextField.setText(String.valueOf(predkosc));
        carStateTextField.setText(samochod.isWlaczony() ? "włączony" : "wyłączony");

        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        odswiezKomponent(skrzynia, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        gearTextField.setText(String.valueOf(skrzynia.getAktBieg()));

        Silnik silnik = samochod.getSilnik();
        odswiezKomponent(silnik, engineNameTextField, enginePriceTextField, engineWeightTextField);
        rpmTextField.setText(String.valueOf(silnik.getObroty()));

        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        odswiezKomponent(sprzeglo, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
        clutchStateTextField.setText(sprzeglo.isWcisniete() ? "wciśnięte" : "zwolnione");

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void odswiezKomponent(Komponent komponent, TextField nazwaField, TextField cenaField, TextField wagaField) {
        nazwaField.setText(komponent.getNazwa());
        cenaField.setText(String.valueOf(komponent.getCena()));
        wagaField.setText(String.valueOf(komponent.getWaga()));
    }

    private void wyczyscPola() {
        modelTextField.setText("");
        registrationTextField.setText("");
        weightTextField.setText("");
        speedTextField.setText("");
        carStateTextField.setText("");

        gearboxNameTextField.setText("");
        gearboxPriceTextField.setText("");
        gearboxWeightTextField.setText("");
        gearTextField.setText("");

        engineNameTextField.setText("");
        enginePriceTextField.setText("");
        engineWeightTextField.setText("");
        rpmTextField.setText("");

        clutchNameTextField.setText("");
        clutchPriceTextField.setText("");
        clutchWeightTextField.setText("");
        clutchStateTextField.setText("");
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
