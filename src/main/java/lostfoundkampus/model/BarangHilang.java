package lostfoundkampus.model;

// INHERITANCE
// BarangHilang mewarisi semua atribut dan method dari Barang
// (id, nama, tahap, getStatus, dll.), lalu menambah data pelapor.
public class BarangHilang extends Barang {

    public static final String JENIS = "HILANG";

    private final String namaPelapor;
    private final String kontakPelapor;

    public BarangHilang(int id, String nama, String deskripsi, String lokasi,
                        String namaPelapor, String kontakPelapor) {
        // super(...) memanggil constructor milik Barang untuk mengisi data umum
        super(id, nama, deskripsi, lokasi);
        this.namaPelapor = namaPelapor;
        this.kontakPelapor = kontakPelapor;
    }

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public String getKontakPelapor() {
        return kontakPelapor;
    }

    // Mengisi method abstract dari Barang
    @Override
    public String getJenis() {
        return JENIS;
    }

    // POLYMORPHISM: tulisan status khusus untuk laporan hilang.
    // getLabelCocok() tidak di-override, jadi tetap memakai "Ada Kecocokan" dari Barang.
    @Override
    protected String getLabelAktif() {
        return "Belum Ditemukan";
    }

    @Override
    protected String getLabelSelesai() {
        return "Sudah Diterima";
    }

    @Override
    protected String getLabelDitutup() {
        return "Ditemukan Sendiri";
    }

    // Detail umum dari Barang (super.getDetail()), ditambah data pelapor
    @Override
    public String getDetail() {
        return super.getDetail()
                + "Pelapor    : " + namaPelapor + "\n"
                + "No. HP     : " + kontakPelapor + "\n";
    }
}
