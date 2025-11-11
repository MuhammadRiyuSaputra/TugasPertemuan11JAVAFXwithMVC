package Controller;

import Model.Hewan;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class Pertemuan11Controller implements Initializable {

    @FXML
    private TextField txtNama;
    @FXML
    private TextField txtJenis;
    @FXML
    private TextField txtUmur;
    @FXML
    private DatePicker txtTanggal;

    @FXML
    private TableView<Hewan> tvHewan;
    @FXML
    private TableColumn<Hewan, String> colNama;
    @FXML
    private TableColumn<Hewan, String> colJenis;
    @FXML
    private TableColumn<Hewan, Integer> colUmur;
    @FXML
    private TableColumn<Hewan, LocalDate> colTanggal;

    private ObservableList<Hewan> dataHewan;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        dataHewan = FXCollections.observableArrayList();

        // Data dummy
        dataHewan.add(new Hewan("Kucing", "Mamalia", 2, LocalDate.now()));
        dataHewan.add(new Hewan("Burung", "Aves", 1, LocalDate.now().minusDays(1)));

        // Mapping kolom dengan property di Hewan (nama method getter tanpa "get")
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        colJenis.setCellValueFactory(new PropertyValueFactory<>("jenis"));
        colUmur.setCellValueFactory(new PropertyValueFactory<>("umur"));
        colTanggal.setCellValueFactory(new PropertyValueFactory<>("tanggal"));

        // Isi TableView
        tvHewan.setItems(dataHewan);

        // Listener: klik baris -> isi ke field
        tvHewan.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldVal, newVal) -> showHewanDetails(newVal)
        );
    }

    private void showHewanDetails(Hewan h) {
        if (h != null) {
            txtNama.setText(h.getNama());
            txtJenis.setText(h.getJenis());
            txtUmur.setText(String.valueOf(h.getUmur()));
            txtTanggal.setValue(h.getTanggal());
        } else {
            clearFields();
        }
    }

    @FXML
    private void tambahHewan(ActionEvent event) {
        String nama = txtNama.getText();
        String jenis = txtJenis.getText();
        String umurText = txtUmur.getText();
        LocalDate tanggal = txtTanggal.getValue();

        if (nama.isEmpty() || jenis.isEmpty() || umurText.isEmpty() || tanggal == null) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Nama, Jenis, Umur, dan Tanggal harus diisi.");
            return;
        }

        int umur;
        try {
            umur = Integer.parseInt(umurText);
            if (umur < 0) {
                showAlert(Alert.AlertType.WARNING, "Input Error", "Umur tidak boleh negatif.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Umur harus berupa angka.");
            return;
        }

        Hewan baru = new Hewan(nama, jenis, umur, tanggal);
        dataHewan.add(baru);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data hewan berhasil ditambahkan.");
    }

    @FXML
    private void editHewan(ActionEvent event) {
        Hewan selected = tvHewan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data hewan yang akan diubah.");
            return;
        }

        String nama = txtNama.getText();
        String jenis = txtJenis.getText();
        String umurText = txtUmur.getText();
        LocalDate tanggal = txtTanggal.getValue();

        if (nama.isEmpty() || jenis.isEmpty() || umurText.isEmpty() || tanggal == null) {
            showAlert(Alert.AlertType.WARNING, "Input Error", "Nama, Jenis, Umur, dan Tanggal harus diisi.");
            return;
        }

        int umur;
        try {
            umur = Integer.parseInt(umurText);
            if (umur < 0) {
                showAlert(Alert.AlertType.WARNING, "Input Error", "Umur tidak boleh negatif.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Umur harus berupa angka.");
            return;
        }

        selected.setNama(nama);
        selected.setJenis(jenis);
        selected.setUmur(umur);
        selected.setTanggal(tanggal);

        tvHewan.refresh();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data hewan berhasil diubah.");
    }

    @FXML
    private void hapusHewan(ActionEvent event) {
        Hewan selected = tvHewan.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih data hewan yang akan dihapus.");
            return;
        }

        dataHewan.remove(selected);
        clearFields();
        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Data hewan berhasil dihapus.");
    }

    private void clearFields() {
        txtNama.clear();
        txtJenis.clear();
        txtUmur.clear();
        txtTanggal.setValue(null);
        tvHewan.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
