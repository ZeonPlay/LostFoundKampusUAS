package lostfoundkampus.util;

import java.util.Optional;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

// Kumpulan pop-up (Alert) yang dipakai di semua halaman.
// Cukup satu baris, misalnya: Pesan.info("Berhasil", "Laporan disimpan.");
public class Pesan {

    // Pop-up biasa, misalnya setelah berhasil menyimpan
    public static void info(String judul, String isi) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    // Pop-up peringatan, misalnya isian kosong atau proses ditolak
    public static void peringatan(String judul, String isi) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);
        alert.showAndWait();
    }

    // Pop-up dengan tombol OK dan Cancel.
    // Hasilnya true kalau pengguna menekan OK.
    public static boolean konfirmasi(String judul, String isi) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(isi);

        Optional<ButtonType> jawaban = alert.showAndWait();
        return jawaban.isPresent() && jawaban.get() == ButtonType.OK;
    }
}
