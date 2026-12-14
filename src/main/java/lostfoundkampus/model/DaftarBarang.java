package lostfoundkampus.model;

import java.util.ArrayList;
import java.util.List;

// Tempat menyimpan semua laporan selama aplikasi berjalan.
// Hanya ada SATU objek DaftarBarang, dan objek yang sama dipakai oleh semua halaman.
public class DaftarBarang {

    // POLYMORPHISM: list bertipe Barang, tapi isinya campuran BarangHilang dan BarangTemuan
    private final ArrayList<Barang> semuaBarang = new ArrayList<>();
    private int idBerikutnya = 1;

    // Memberi ID baru: 1, 2, 3, dan seterusnya. ID tidak pernah dipakai dua kali.
    public int buatId() {
        int id = idBerikutnya;
        idBerikutnya = idBerikutnya + 1;
        return id;
    }

    public void tambah(Barang barang) {
        semuaBarang.add(barang);
    }

    public int jumlah() {
        return semuaBarang.size();
    }

    // Mencari laporan yang nama, deskripsi, atau lokasinya mengandung kata kunci.
    // Huruf besar dan kecil dianggap sama. Kata kunci kosong = semua laporan.
    // jenis boleh "HILANG", "TEMUAN", atau null (artinya semua jenis).
    public List<Barang> cari(String kataKunci, String jenis) {
        String kunci = kataKunci.trim().toLowerCase();
        List<Barang> hasil = new ArrayList<>();

        for (Barang barang : semuaBarang) {
            boolean jenisSesuai = (jenis == null) || barang.getJenis().equals(jenis);

            boolean teksSesuai = barang.getNama().toLowerCase().contains(kunci)
                    || barang.getDeskripsi().toLowerCase().contains(kunci)
                    || barang.getLokasi().toLowerCase().contains(kunci);

            if (jenisSesuai && teksSesuai) {
                hasil.add(barang);
            }
        }
        return hasil;
    }

    // Mengambil satu laporan berdasarkan ID. Hasilnya null kalau tidak ada.
    public Barang cariById(int id) {
        for (Barang barang : semuaBarang) {
            if (barang.getId() == id) {
                return barang;
            }
        }
        return null;
    }

    // Mengambil laporan dengan jenis dan tahap tertentu.
    // Contoh: cariTahap("TEMUAN", Barang.TAHAP_COCOK) = semua temuan yang sudah dicocokkan.
    public List<Barang> cariTahap(String jenis, int tahap) {
        List<Barang> hasil = new ArrayList<>();

        for (Barang barang : semuaBarang) {
            if (barang.getJenis().equals(jenis) && barang.getTahap() == tahap) {
                hasil.add(barang);
            }
        }
        return hasil;
    }

    // Sama seperti cariTahap, tapi yang dikembalikan hanya jumlahnya (dipakai di Beranda)
    public int hitung(String jenis, int tahap) {
        return cariTahap(jenis, tahap).size();
    }

    // Mengambil beberapa laporan paling baru, yang terbaru di urutan pertama.
    // Karena laporan baru selalu ditambah di belakang list, kita baca dari belakang.
    public List<Barang> terbaru(int jumlahMaksimal) {
        List<Barang> hasil = new ArrayList<>();

        for (int i = semuaBarang.size() - 1; i >= 0; i--) {
            if (hasil.size() == jumlahMaksimal) {
                break;
            }
            hasil.add(semuaBarang.get(i));
        }
        return hasil;
    }
}
