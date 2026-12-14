package lostfoundkampus.model;

// Exception buatan sendiri, dilempar oleh ProsesLaporan saat sebuah proses ditolak.
// Contoh: laporan yang sudah selesai mau dicocokkan lagi.
//
// INHERITANCE: mewarisi class Exception bawaan Java, jadi otomatis punya getMessage().
// Pesannya ditulis dalam bahasa biasa supaya bisa langsung ditampilkan ke pengguna.
public class LaporanException extends Exception {

    public LaporanException(String pesan) {
        super(pesan);
    }
}
