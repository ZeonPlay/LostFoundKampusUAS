package lostfoundkampus;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lostfoundkampus.halaman.HalamanBeranda;
import lostfoundkampus.halaman.HalamanDaftarLaporan;
import lostfoundkampus.halaman.HalamanLaporHilang;
import lostfoundkampus.halaman.HalamanLaporTemuan;
import lostfoundkampus.halaman.HalamanPencocokan;
import lostfoundkampus.halaman.HalamanSerahTerima;
import lostfoundkampus.halaman.JendelaUtama;
import lostfoundkampus.model.DaftarBarang;
import lostfoundkampus.model.DataContoh;
import lostfoundkampus.model.ProsesLaporan;

// Titik awal aplikasi.
// INHERITANCE: Main mewarisi Application milik JavaFX, lalu mengisi method start().
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Siapkan data.
        //    Hanya ada satu DaftarBarang, dan objek yang sama diberikan ke semua halaman.
        //    Karena itu laporan yang disimpan di satu halaman langsung terlihat di halaman lain.
        DaftarBarang daftar = new DaftarBarang();
        DataContoh.isi(daftar);
        ProsesLaporan proses = new ProsesLaporan(daftar);

        // 2. Buat keenam halaman (dua untuk setiap anggota)
        HalamanBeranda beranda = new HalamanBeranda(daftar);                            // Anggota 1
        HalamanDaftarLaporan daftarLaporan = new HalamanDaftarLaporan(daftar, proses);  // Anggota 1
        HalamanLaporHilang laporHilang = new HalamanLaporHilang(daftar);                // Anggota 2
        HalamanLaporTemuan laporTemuan = new HalamanLaporTemuan(daftar);                // Anggota 2
        HalamanPencocokan pencocokan = new HalamanPencocokan(daftar, proses);           // Anggota 3
        HalamanSerahTerima serahTerima = new HalamanSerahTerima(daftar, proses);        // Anggota 3

        // 3. Susun menu di sebelah kiri, lalu buka Beranda
        JendelaUtama jendela = new JendelaUtama();
        jendela.tambahKelompok("Utama", beranda, daftarLaporan);
        jendela.tambahKelompok("Lapor", laporHilang, laporTemuan);
        jendela.tambahKelompok("Proses", pencocokan, serahTerima);
        jendela.buka(beranda);

        // 4. Tampilkan jendela, pakai gaya dari file gaya.css
        Scene scene = new Scene(jendela.getAkar(), 1080, 700);
        scene.getStylesheets().add(Main.class.getResource("gaya.css").toExternalForm());

        stage.setTitle("Lost and Found Kampus");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
