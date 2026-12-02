package controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Mahasiswa;

public class MahasiswaController implements Initializable {

    @FXML
    private TableView<Mahasiswa> tableMahasiswa;

    @FXML
    private TableColumn<Mahasiswa, String> colNim;

    @FXML
    private TableColumn<Mahasiswa, String> colNama;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        colNim.setCellValueFactory(new PropertyValueFactory<>("nim"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));

        ObservableList<Mahasiswa> dataMahasiswa = FXCollections.observableArrayList(
            new Mahasiswa(1, "Muhammad Alif Ramadhan", "2510817310009"),
            new Mahasiswa(2, "Muhammad Fadhil Akbar", "2510817310008"),
            new Mahasiswa(3, "Muhammad Zaki Pratama", "2510817310010"),
            new Mahasiswa(4, "Muhammad Rayhan Al-Ghifari", "2510817310004"),
            new Mahasiswa(5, "Muhammad Ilham Saputra", "2510817310005"),
            new Mahasiswa(6, "Muhammad Rizky Maulana", "2510817310006"),
            new Mahasiswa(7, "Muhammad Rafly Ash-Shadiq", "2510817310007"),
            new Mahasiswa(8, "Muhammad Farhan Hidayat", "2510817310003"),
            new Mahasiswa(9, "Muhammad Naufal Hakim", "2510817310002"),
            new Mahasiswa(10, "Muhammad Syahrul Gunawan", "2510817310001")
        );

        tableMahasiswa.setItems(dataMahasiswa);
    }
}