package lostfoundkampus.model;

// Semua aturan untuk memproses laporan ada di class ini:
// mencocokkan, serah terima, membatalkan pasangan, dan menutup laporan hilang.
//
// Setiap method memeriksa dulu apakah prosesnya boleh dilakukan.
// Kalau tidak boleh, method melempar LaporanException berisi alasannya,
// lalu halaman yang memanggil akan menampilkan alasan itu ke pengguna.
public class ProsesLaporan {

    private final DaftarBarang daftar;

    public ProsesLaporan(DaftarBarang daftar) {
        this.daftar = daftar;
    }


    // Memasangkan satu barang temuan dengan satu laporan barang hilang.
    public void cocokkan(int idTemuan, int idHilang) throws LaporanException {
        Barang temuan = ambilLaporan(idTemuan);
        Barang hilang = ambilLaporan(idHilang);

        // instanceof dipakai untuk mengecek jenis objek yang sebenarnya
        if (!(temuan instanceof BarangTemuan)) {
            throw new LaporanException("ID " + idTemuan + " bukan laporan barang temuan.");
        }
        if (!(hilang instanceof BarangHilang)) {
            throw new LaporanException("ID " + idHilang + " bukan laporan barang hilang.");
        }
        if (!temuan.isAktif() || !hilang.isAktif()) {
            throw new LaporanException("Kedua laporan harus masih aktif (belum dicocokkan, selesai, atau ditutup).");
        }

        // Lolos semua pemeriksaan: keduanya jadi COCOK dan saling menyimpan ID pasangannya
        temuan.setTahap(Barang.TAHAP_COCOK);
        hilang.setTahap(Barang.TAHAP_COCOK);
        temuan.setIdTerkait(hilang.getId());
        hilang.setIdTerkait(temuan.getId());
    }


    // Mencatat bahwa barang sudah dikembalikan ke pemiliknya.
    // Laporan ini dan pasangannya selesai bersamaan.
    public void serahTerima(int idLaporan) throws LaporanException {
        Barang laporan = ambilLaporan(idLaporan);

        if (!laporan.isCocok()) {
            throw new LaporanException("Laporan ini belum dicocokkan. Lakukan pencocokan terlebih dahulu.");
        }

        Barang pasangan = daftar.cariById(laporan.getIdTerkait());
        if (pasangan == null || !pasangan.isCocok()) {
            throw new LaporanException("Data pasangan tidak valid, serah terima dibatalkan.");
        }

        laporan.setTahap(Barang.TAHAP_SELESAI);
        pasangan.setTahap(Barang.TAHAP_SELESAI);
    }


    // Membatalkan pasangan yang ternyata keliru. Kedua laporan kembali aktif.
    public void batalkanKecocokan(int idLaporan) throws LaporanException {
        Barang laporan = ambilLaporan(idLaporan);

        if (!laporan.isCocok()) {
            throw new LaporanException("Laporan ini tidak sedang dalam status cocok.");
        }

        Barang pasangan = daftar.cariById(laporan.getIdTerkait());

        laporan.setTahap(Barang.TAHAP_AKTIF);
        laporan.setIdTerkait(Barang.TANPA_PASANGAN);

        if (pasangan != null) {
            pasangan.setTahap(Barang.TAHAP_AKTIF);
            pasangan.setIdTerkait(Barang.TANPA_PASANGAN);
        }
    }


    // Menutup laporan hilang karena pemiliknya sudah menemukan barangnya sendiri.
    public void tutupLaporanHilang(int idLaporan) throws LaporanException {
        Barang laporan = ambilLaporan(idLaporan);

        if (!(laporan instanceof BarangHilang)) {
            throw new LaporanException("Laporan ini bukan laporan barang hilang.");
        }
        if (!laporan.isAktif()) {
            throw new LaporanException("Laporan ini sudah dicocokkan, selesai, atau sudah ditutup.");
        }

        laporan.setTahap(Barang.TAHAP_DITUTUP);
    }


    // Mengambil laporan dari daftar. Kalau ID-nya tidak ada, langsung dilempar exception
    // supaya keempat method di atas tidak perlu mengecek null satu per satu.
    private Barang ambilLaporan(int id) throws LaporanException {
        Barang barang = daftar.cariById(id);
        if (barang == null) {
            throw new LaporanException("Laporan dengan ID " + id + " tidak ditemukan.");
        }
        return barang;
    }
}
