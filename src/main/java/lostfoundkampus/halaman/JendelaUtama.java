package lostfoundkampus.halaman;

import java.util.ArrayList;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

// Bingkai jendela aplikasi: menu di sebelah kiri, halaman yang sedang dibuka di tengah.
//
// POLYMORPHISM
// Class ini hanya mengenal tipe Halaman. Ia tidak pernah menyebut HalamanBeranda,
// HalamanPencocokan, dan seterusnya. Kalau nanti ada halaman ketujuh,
// class ini tidak perlu diubah sama sekali.
public class JendelaUtama {

    private final BorderPane akar = new BorderPane();
    private final VBox menu = new VBox();

    // Dua list ini berpasangan: tombol ke-0 membuka halaman ke-0, dan seterusnya
    private final ArrayList<Halaman> daftarHalaman = new ArrayList<>();
    private final ArrayList<Button> daftarTombol = new ArrayList<>();

    public JendelaUtama() {
        Label namaAplikasi = new Label("Lost & Found\nKampus");
        namaAplikasi.getStyleClass().add("menu-judul");

        menu.getChildren().add(namaAplikasi);
        menu.getStyleClass().add("menu");
        menu.setPrefWidth(210);

        akar.setLeft(menu);
    }

    // Menambah satu kelompok menu, contoh: tambahKelompok("Lapor", laporHilang, laporTemuan)
    // Tanda titik tiga (Halaman...) artinya boleh diisi berapa pun halaman.
    public void tambahKelompok(String namaKelompok, Halaman... halamanHalaman) {
        Label labelKelompok = new Label(namaKelompok.toUpperCase());
        labelKelompok.getStyleClass().add("menu-kelompok");
        menu.getChildren().add(labelKelompok);

        for (Halaman halaman : halamanHalaman) {
            Button tombol = new Button(halaman.getJudul());
            tombol.getStyleClass().add("menu-tombol");
            tombol.setMaxWidth(Double.MAX_VALUE);
            tombol.setOnAction(event -> buka(halaman));

            menu.getChildren().add(tombol);
            daftarHalaman.add(halaman);
            daftarTombol.add(tombol);
        }
    }

    // Menampilkan sebuah halaman di bagian tengah jendela
    public void buka(Halaman halaman) {
        // Tampilan harus sudah tersusun dulu (tabel, ComboBox, dll. sudah siap),
        // baru datanya dimuat lewat segarkan().
        Parent tampilan = halaman.getTampilan();

        // POLYMORPHISM: segarkan() yang dijalankan adalah milik halaman itu sendiri
        halaman.segarkan();
        akar.setCenter(tampilan);

        // Tandai tombol menu halaman yang sedang dibuka (warnanya diatur di gaya.css)
        for (int i = 0; i < daftarHalaman.size(); i++) {
            Button tombol = daftarTombol.get(i);
            tombol.getStyleClass().remove("aktif");

            if (daftarHalaman.get(i) == halaman) {
                tombol.getStyleClass().add("aktif");
            }
        }
    }

    public Parent getAkar() {
        return akar;
    }
}
