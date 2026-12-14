package lostfoundkampus.model;

// INHERITANCE
// BarangTemuan mewarisi semua isi Barang, lalu menambah data penemu
// dan tempat barang itu dititipkan.
public class BarangTemuan extends Barang {

    public static final String JENIS = "TEMUAN";

    private final String namaPenemu;
    private final String lokasiPenyimpanan;

    public BarangTemuan(int id, String nama, String deskripsi, String lokasi,
                        String namaPenemu, String lokasiPenyimpanan) {
        super(id, nama, deskripsi, lokasi);
        this.namaPenemu = namaPenemu;
        this.lokasiPenyimpanan = lokasiPenyimpanan;
    }

    public String getNamaPenemu() {
        return namaPenemu;
    }

    public String getLokasiPenyimpanan() {
        return lokasiPenyimpanan;
    }

    @Override
    public String getJenis() {
        return JENIS;
    }

    // POLYMORPHISM: tulisan status khusus untuk barang temuan
    @Override
    protected String getLabelAktif() {
        return "Menunggu Pemilik";
    }

    @Override
    protected String getLabelSelesai() {
        return "Sudah Diserahkan";
    }

    @Override
    public String getDetail() {
        return super.getDetail()
                + "Penemu     : " + namaPenemu + "\n"
                + "Disimpan di: " + lokasiPenyimpanan + "\n";
    }
}
