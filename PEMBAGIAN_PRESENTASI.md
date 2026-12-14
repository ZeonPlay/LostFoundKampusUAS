# Pembagian Presentasi

Siapa menjelaskan apa, urutan demo, dan bahan tanya jawab.
Penjelasan kode yang lebih lengkap ada di [DOKUMENTASI.md](DOKUMENTASI.md).

> **Ingat aturannya:** saat tanya jawab, hanya anggota yang ditanya yang boleh
> menjawab. Anggota lain tidak boleh membantu. Jadi setiap orang harus menguasai
> bagiannya sendiri **dan** bagian "Wajib dikuasai semua anggota" di bawah.

---

## Ringkasan pembagian

| | Anggota 1 | Anggota 2 | Anggota 3 |
|---|---|---|---|
| **Nama** | _isi_ | _isi_ | _isi_ |
| **Halaman** | 1. Beranda<br>2. Daftar Laporan | 3. Lapor Barang Hilang<br>4. Lapor Barang Temuan | 5. Pencocokan<br>6. Serah Terima |
| **File halaman** | `HalamanBeranda`<br>`HalamanDaftarLaporan` | `HalamanFormLaporan`<br>`HalamanLaporHilang`<br>`HalamanLaporTemuan` | `HalamanPencocokan`<br>`HalamanSerahTerima` |
| **File pendukung** | `Main`<br>`Launcher`<br>`JendelaUtama`<br>`DaftarBarang`<br>`DataContoh` | `Barang`<br>`BarangHilang`<br>`BarangTemuan`<br>`Halaman` | `ProsesLaporan`<br>`LaporanException`<br>`Pesan`<br>`gaya.css` |
| **Pilar PBO yang dijelaskan** | Encapsulation | Inheritance & Abstraction | Polymorphism |
| **Tugas tambahan** | Pembukaan | – | Penutup |

Pilar PBO dibagi sesuai tempat pilar itu paling terlihat di kode masing-masing:

- **Anggota 1 → Encapsulation.** Data disimpan `private` di `DaftarBarang` dan
  `Barang`, dan halamannya hanya membaca lewat getter.
- **Anggota 2 → Inheritance & Abstraction.** Halaman form-nya adalah contoh
  pewarisan 3 tingkat (`Halaman` → `HalamanFormLaporan` → `HalamanLaporHilang`),
  dan class induknya abstract. Anggota 2 juga menjelaskan `Barang` karena form-nya
  yang membuat objek `BarangHilang` dan `BarangTemuan`.
- **Anggota 3 → Polymorphism.** Halamannya memakai `getStatus()` yang berbeda per
  jenis laporan, dan bisa menunjukkan bagaimana `JendelaUtama` memanggil
  `segarkan()` milik halaman mana pun.

---

## File yang difokuskan tiap anggota

File dibagi dua jenis:

- **Fokus utama:** file halaman sendiri, pahami baris per baris.
- **Pendukung:** cukup paham gunanya dan method pentingnya.

Semua path di bawah berada di dalam `src/main/java/lostfoundkampus/`, kecuali
`gaya.css` yang ada di `src/main/resources/lostfoundkampus/`.

### Anggota 1: Beranda & Daftar Laporan

| File | Jenis | Baris | Yang perlu dipahami |
|---|---|---|---|
| `halaman/HalamanBeranda.java` | Fokus utama | 94 | `buatIsi()`, `buatKartu()`, `segarkan()` |
| `halaman/HalamanDaftarLaporan.java` | Fokus utama | 152 | `segarkan()`, `tampilkanDetail()`, `tutupLaporan()`, listener tabel |
| `Main.java` | Pendukung | 59 | 4 langkah di `start()`, untuk pembukaan |
| `Launcher.java` | Pendukung | 13 | Kenapa NetBeans menjalankan file ini, bukan `Main` |
| `halaman/JendelaUtama.java` | Pendukung | 80 | `tambahKelompok()`, `buka()` |
| `model/DaftarBarang.java` | Pendukung | 91 | `cari()`, `hitung()`, `terbaru()`, `cariById()` |
| `model/DataContoh.java` | Pendukung | 54 | Isi 7 laporan awal dan keadaannya |

### Anggota 2: Lapor Barang Hilang & Lapor Barang Temuan

| File | Jenis | Baris | Yang perlu dipahami |
|---|---|---|---|
| `halaman/HalamanFormLaporan.java` | Fokus utama | 146 | Method abstract, `buatIsi()`, urutan `simpan()` |
| `halaman/HalamanLaporHilang.java` | Fokus utama | 62 | `buatLaporan()`, cek No. HP di `periksaKeterangan()` |
| `halaman/HalamanLaporTemuan.java` | Fokus utama | 43 | `buatLaporan()`, kenapa `periksaKeterangan()` tidak di-override |
| `halaman/Halaman.java` | Pendukung | 112 | Class abstract, `buatIsi()`, `segarkan()`, alat bantu tabel |
| `model/Barang.java` | Pendukung | 165 | Class abstract, atribut private, setter, `getStatus()`, `getDetail()` |
| `model/BarangHilang.java` | Pendukung | 59 | `extends`, `super(...)`, `@Override` label status |
| `model/BarangTemuan.java` | Pendukung | 50 | Sama seperti `BarangHilang` |

### Anggota 3: Pencocokan & Serah Terima

| File | Jenis | Baris | Yang perlu dipahami |
|---|---|---|---|
| `halaman/HalamanPencocokan.java` | Fokus utama | 183 | `segarkan()`, `perbaruiPilihan()`, `cocokkan()`, `batalkan()`, kolom Barang Hilang |
| `halaman/HalamanSerahTerima.java` | Fokus utama | 133 | `tambahKolomPemilik()`, `cariPemilik()`, `serahkan()` |
| `model/ProsesLaporan.java` | Pendukung | 105 | Pemeriksaan di keempat method, `throw`, `ambilLaporan()` |
| `model/LaporanException.java` | Pendukung | 13 | `extends Exception`, kenapa memakai exception |
| `util/Pesan.java` | Pendukung | 41 | `info()`, `peringatan()`, `konfirmasi()` |
| `gaya.css` | Pendukung | 128 | Warna baris terpilih (`.table-row-cell:filled:selected`) |

### Catatan pembagian

- **Anggota 2 punya baris paling banyak**, tapi file halamannya paling sederhana
  (form 5 kolom). Sebagian besar barisnya ada di file induk (`Barang`, `Halaman`),
  yang dipakai untuk menjelaskan Inheritance & Abstraction.
- **Anggota 3 punya halaman paling rumit**: ada listener, kolom manual dengan
  `setCellValueFactory`, dan exception. Mulai latihan dari dua file ini lebih dulu.
- **Semua anggota sebaiknya sekilas membaca `Barang.java` dan `Halaman.java`.**
  Dua file ini induk dari semuanya, dan pertanyaan umum soal 4 pilar PBO bisa
  ditujukan ke siapa saja.

---

## Urutan presentasi

Perkiraan total 12–15 menit. Demo dibuat bersambung: data yang dibuat Anggota 2
dipakai Anggota 3, lalu hasil akhirnya dicek lagi di Beranda.

| Urutan | Siapa | Isi | Waktu |
|---|---|---|---|
| 1 | Anggota 1 | Pembukaan: tema, masalah yang diselesaikan, peta 6 halaman | 1–2 menit |
| 2 | Anggota 1 | Demo + kode Beranda & Daftar Laporan, Encapsulation | 3 menit |
| 3 | Anggota 2 | Demo + kode Lapor Hilang & Lapor Temuan, Inheritance & Abstraction | 3–4 menit |
| 4 | Anggota 3 | Demo + kode Pencocokan & Serah Terima, Polymorphism | 3–4 menit |
| 5 | Anggota 3 | Penutup: kembali ke Beranda, tunjukkan angka yang berubah | 1 menit |

**Sebelum mulai:** jalankan aplikasi baru (Run di NetBeans) supaya datanya
kembali ke 7 laporan contoh. Angka-angka di bawah mengikuti kondisi awal itu.

---

## Anggota 1: Beranda & Daftar Laporan

### Pembukaan

- Tema: Lost and Found Kampus. Barang hilang dan barang temuan sering tidak
  pernah "bertemu" karena laporannya tercatat di tempat berbeda.
- Aplikasi ini mencatat keduanya di satu tempat, mencocokkannya, lalu mencatat
  serah terima ke pemilik.
- Tunjukkan menu kiri: 3 kelompok (Utama, Lapor, Proses), masing-masing 2 halaman,
  satu kelompok untuk satu anggota.

### Demo

1. **Beranda:** tunjukkan 5 kartu. Kondisi awal: Total **7**, Hilang belum
   ditemukan **2**, Temuan menunggu **1**, Menunggu serah terima **1**, Sudah
   dikembalikan **1**.
2. **Daftar Laporan:**
   - Ketik `kalkulator`, tekan Enter → muncul 2 laporan.
   - Ganti jenis ke `HILANG` → tinggal 1.
   - Klik **Tampilkan Semua**.
   - Klik baris ID 1 (laporan hilang) dan ID 2 (laporan temuan). Tunjukkan bahwa
     isi kotak detailnya berbeda: yang hilang memuat Pelapor dan No. HP, yang temuan
     memuat Penemu dan tempat disimpan.
   - Klik baris ID 7 (Flashdisk) → tombol Tutup aktif → klik, pilih OK →
     status jadi **Ditemukan Sendiri**.
   - Klik baris ID 4 (temuan) → tombol Tutup mati, karena yang bisa ditutup
     hanya laporan hilang.

### Kode yang ditunjukkan

| File | Bagian | Yang dijelaskan |
|---|---|---|
| `Main.java` | `start()` | 4 langkah: siapkan data, buat 6 halaman, susun menu, tampilkan jendela. Hanya ada **satu** `DaftarBarang` yang dipakai semua halaman. |
| `JendelaUtama.java` | `buka()` | Setiap menu diklik: ambil tampilan → `segarkan()` → tampilkan |
| `HalamanBeranda.java` | `segarkan()` | Angka dihitung ulang setiap kali Beranda dibuka |
| `HalamanDaftarLaporan.java` | `segarkan()`, `tampilkanDetail()` | Pencarian, dan `instanceof` untuk tombol Tutup |
| `DaftarBarang.java` | `cari()`, `hitung()` | Cara mencari dan menghitung laporan |

### Pilar: Encapsulation

- Buka `Barang.java`: semua atribut `private`.
- Yang punya setter hanya `tahap` dan `idTerkait`. Setter-nya memeriksa nilai
  dulu, contohnya `setTahap(9)` diabaikan karena tahap hanya 0–3.
- Buka `DaftarBarang.java`: `semuaBarang` juga `private`. Halaman tidak bisa
  mengubah list secara langsung, hanya lewat `tambah()`, `cari()`, dan seterusnya.

### Pertanyaan yang mungkin ditanyakan

**Kenapa angka Beranda langsung berubah setelah lapor barang di halaman lain?**
Semua halaman memakai objek `DaftarBarang` yang sama. Setiap kali menu Beranda
diklik, `JendelaUtama.buka()` memanggil `segarkan()`, dan `HalamanBeranda`
menghitung ulang angkanya di method itu.

**Kenapa "Menunggu serah terima" hanya menghitung TEMUAN?**
Satu pasangan terdiri dari 1 temuan dan 1 hilang. Kalau dua-duanya dihitung,
angkanya jadi dobel.

**Bagaimana pencarian bekerja?**
`DaftarBarang.cari()` mengubah kata kunci dan teks laporan menjadi huruf kecil
dengan `toLowerCase()`, lalu mengecek dengan `contains()` di nama, deskripsi,
dan lokasi. Kata kunci kosong cocok dengan semua laporan.

**Kenapa tombol Tutup kadang tidak bisa diklik?**
Tombol itu hanya aktif untuk `BarangHilang` (dicek dengan `instanceof`) yang
masih aktif (`isAktif()`).

**Bagaimana tabel tahu baris mana yang dipilih?**
Lewat *listener* pada `selectedItemProperty()`. Setiap kali pilihan berubah,
`tampilkanDetail()` dipanggil dengan laporan yang baru dipilih.

**Kenapa `nama` tidak punya setter?**
Nama, deskripsi, dan lokasi tidak berubah setelah laporan dibuat, jadi dibuat
`final` tanpa setter. Yang berubah hanya status (`tahap`) dan pasangannya (`idTerkait`).

**Apa isi `Main.java`?**
Menyiapkan data, membuat 6 halaman, menyusun menu, lalu menampilkan jendela.
`Main` mewarisi `Application` milik JavaFX.

---

## Anggota 2: Lapor Barang Hilang & Lapor Barang Temuan

### Demo

1. **Lapor Barang Hilang:**
   - Klik Simpan dengan form kosong → peringatan "Data Belum Lengkap".
   - Isi: `Jaket almamater` / `Biru, ukuran L, ada nama di kerah` /
     `Gedung C lantai 1` / `Nadia` / No. HP `0812`.
   - Klik Simpan → peringatan No. HP harus 10–13 digit.
   - Ganti No. HP jadi `0812-3456-7890` → Simpan → **tercatat dengan ID 8**.
2. **Lapor Barang Temuan:**
   - Tunjukkan bahwa form-nya sama, tapi label kolom 3–5 berbeda.
   - Isi: `Kunci motor Honda` / `Gantungan boneka beruang` / `Parkiran FMIPA` /
     `Rudi` / `Pos satpam Gedung B` → Simpan → **tercatat dengan ID 9**.
   - Sampaikan: "Kunci motor ini nanti dicocokkan oleh Anggota 3."

### Kode yang ditunjukkan

| File | Bagian | Yang dijelaskan |
|---|---|---|
| `Barang.java` | `abstract class`, `getJenis()`, `getStatus()` | Induk semua laporan |
| `BarangHilang.java` | `extends Barang`, `super(...)`, `@Override` | Mewarisi Barang lalu menambah data pelapor |
| `Halaman.java` | `abstract class`, `buatIsi()` | Induk semua halaman |
| `HalamanFormLaporan.java` | method abstract, `simpan()` | Bagian yang sama untuk kedua form |
| `HalamanLaporHilang.java` | `buatLaporan()`, `periksaKeterangan()` | Bagian khusus form hilang |
| `HalamanLaporTemuan.java` | `buatLaporan()` | Bagian khusus form temuan |

### Pilar: Inheritance & Abstraction

**Inheritance**, tunjukkan dua rantai:

```
Barang  ──►  BarangHilang, BarangTemuan
Halaman ──►  HalamanFormLaporan ──►  HalamanLaporHilang, HalamanLaporTemuan
```

- `BarangHilang` tidak menulis ulang `id`, `nama`, `getStatus()`, dan lainnya.
  Semuanya diwarisi dari `Barang`. Ia hanya menambah `namaPelapor` dan `kontakPelapor`.
- `super(id, nama, deskripsi, lokasi)` memanggil constructor milik `Barang`.
- `HalamanLaporHilang` hanya berisi sekitar 60 baris, karena form, tombol, dan
  cara simpannya sudah diwarisi dari `HalamanFormLaporan`.

**Abstraction:**

- `Barang`, `Halaman`, dan `HalamanFormLaporan` adalah class abstract dan tidak
  bisa di-`new`.
- Alasannya: tidak ada laporan yang "cuma barang", tidak ada halaman tanpa isi,
  dan tidak ada form "laporan umum".
- Method abstract (`getJenis()`, `buatIsi()`, `buatLaporan()`) wajib diisi class
  anak. Kalau lupa, program tidak bisa di-compile.

### Pertanyaan yang mungkin ditanyakan

**Kenapa ada `HalamanFormLaporan`?**
Kedua form punya 5 kolom dan cara simpan yang sama. Kalau tidak ada class
induk, kode yang sama harus ditulis dua kali.

**Kenapa `HalamanFormLaporan` abstract?**
Tidak ada form "laporan umum". `buatLaporan()` tidak bisa diisi tanpa tahu
jenis laporannya, jadi dibiarkan abstract dan diisi oleh class anak.

**Bagaimana form tahu harus membuat `BarangHilang` atau `BarangTemuan`?**
`simpan()` memanggil `buatLaporan()`. Yang dijalankan adalah versi milik
halaman yang sedang dipakai. `HalamanLaporHilang` membuat `new BarangHilang(...)`,
dan `HalamanLaporTemuan` membuat `new BarangTemuan(...)`.

**Kenapa hanya form hilang yang mengecek No. HP?**
`HalamanLaporHilang` meng-override `periksaKeterangan()`. `HalamanLaporTemuan`
tidak, jadi memakai versi dari `HalamanFormLaporan` yang selalu `return null` (lolos).

**Bagaimana No. HP dicek?**
Spasi dan strip dibuang dulu. Lalu dicek satu per satu: harus diawali `0`,
panjangnya 10–13, dan setiap karakternya angka (`Character.isDigit`).

**Apa beda abstract class dengan class biasa?**
Abstract class tidak bisa di-`new` dan boleh punya method tanpa isi
(method abstract) yang wajib diisi class anak.

**Apa fungsi `super`?**
`super(...)` memanggil constructor class induk. `super.getDetail()` memanggil
versi `getDetail()` milik class induk, lalu hasilnya ditambah data milik class anak.

**Dari mana ID laporan baru?**
`DaftarBarang.buatId()`, yang memberi 1, 2, 3, dan seterusnya. ID tidak pernah
dipakai dua kali.

---

## Anggota 3: Pencocokan & Serah Terima

### Demo

1. **Pencocokan:**
   - Tunjukkan tombol **Cocokkan** masih mati, karena belum ada yang dipilih.
   - Klik **Kunci motor Honda (ID 9)** di tabel kiri. Ringkasan menulis
     "Temuan: Kunci motor Honda (ID 9)", tapi tombol masih mati.
   - Klik **Kunci motor (ID 3)** di tabel kanan. Tombol jadi aktif.
   - Klik Cocokkan → keduanya pindah ke tabel pasangan.
   - Pilih pasangan **Kalkulator (ID 6)** → **Batalkan Pasangan** → keduanya
     kembali ke tabel atas. Cocokkan lagi ID 6 dengan ID 5.
2. **Serah Terima:**
   - Tabel atas berisi Kunci motor Honda dan Kalkulator Casio, lengkap dengan nama
     dan No. HP pemiliknya.
   - Pilih Kunci motor Honda → Konfirmasi → OK → pindah ke Riwayat dengan status
     **Sudah Diserahkan**.

### Kode yang ditunjukkan

| File | Bagian | Yang dijelaskan |
|---|---|---|
| `HalamanPencocokan.java` | `segarkan()`, `perbaruiPilihan()`, `cocokkan()` | Isi 3 tabel, aturan tombol, aksi cocokkan |
| `HalamanSerahTerima.java` | `tambahKolomPemilik()`, `cariPemilik()`, `serahkan()` | Data pemilik dari laporan pasangan |
| `ProsesLaporan.java` | `cocokkan()`, `serahTerima()` | Pemeriksaan aturan dan `throw` |
| `LaporanException.java` | `extends Exception` | Exception buatan sendiri |

### Pilar: Polymorphism

Tunjukkan tiga contoh:

1. **`JendelaUtama.buka()`** memanggil `halaman.segarkan()`. Kodenya satu baris,
   tapi yang dijalankan bisa `segarkan()` milik Beranda, Pencocokan, atau Serah
   Terima, tergantung halaman yang dibuka.
2. **Kolom Status** memanggil `getStatus()`. Di tabel Riwayat, temuan tertulis
   "Sudah Diserahkan". Kalau dibuka di Daftar Laporan, laporan hilang pasangannya
   tertulis "Sudah Diterima". Method-nya sama, tulisannya berbeda karena
   `BarangTemuan` dan `BarangHilang` meng-override `getLabelSelesai()` secara berbeda.
3. **`DaftarBarang`** menyimpan `ArrayList<Barang>`, tapi isinya campuran
   `BarangHilang` dan `BarangTemuan`.

### Penutup

- Buka **Beranda** lagi. Hasil akhir setelah semua demo: Total **9**, Hilang
  belum ditemukan **1** (jaket), Temuan menunggu **1** (tumbler), Menunggu serah
  terima **1** (kalkulator), Sudah dikembalikan **2**.
- Ringkas: 6 halaman, 4 pilar PBO, semua aturan ada di model, dan setiap
  penolakan ditangani dengan exception.

### Pertanyaan yang mungkin ditanyakan

**Apa yang terjadi saat Cocokkan ditekan?**
`ProsesLaporan.cocokkan()` mengecek: kedua ID ada, yang pertama benar-benar
temuan dan yang kedua hilang (`instanceof`), dan keduanya masih AKTIF. Kalau
lolos, keduanya jadi `TAHAP_COCOK` dan saling menyimpan ID pasangannya di `idTerkait`.

**Kenapa tombol Cocokkan kadang tidak bisa diklik?**
Tombol itu baru aktif kalau kedua tabel sudah ada pilihannya. Yang mengatur
adalah `perbaruiPilihan()`, yang dipanggil *listener* setiap kali pilihan berubah.

**Bagaimana kesalahan ditangani?**
`ProsesLaporan` melempar `LaporanException` dengan `throw`. Halaman menangkapnya
dengan `try-catch`, lalu menampilkan `e.getMessage()` di pop-up peringatan.

**Kenapa memakai exception, bukan `return false`?**
Exception membawa pesan alasan penolakan. Karena `LaporanException` mewarisi
`Exception`, Java memaksa setiap pemanggil menanganinya dengan `try-catch`.

**Kenapa tabel pasangan dan tabel Serah Terima hanya berisi laporan temuan?**
Supaya satu pasangan tampil satu baris. Data laporan hilangnya diambil lewat
`cariById(getIdTerkait())`.

**Kenapa kolom Pemilik tidak memakai `tambahKolom()`?**
`tambahKolom()` mengambil data dari baris itu sendiri. Nama pemilik ada di
laporan hilang pasangannya, jadi kolomnya ditulis manual dengan
`setCellValueFactory`, yang mencari pasangan dulu lewat `cariPemilik()`.

**Kenapa cast `(BarangHilang)` di `cariPemilik()` aman?**
Pasangan laporan temuan pasti laporan hilang, karena `cocokkan()` sudah
memastikannya dengan `instanceof`.

**Bisakah serah terima dibatalkan?**
Tidak. Karena itu ada pop-up konfirmasi sebelum `proses.serahTerima()` dipanggil.

**Apa beda overriding dan overloading?**
Overriding: method dengan nama dan parameter **sama** di class anak menimpa
milik induk (ini yang dipakai di aplikasi). Overloading: method dengan nama sama
tapi parameter **berbeda** di class yang sama.

---

## Wajib dikuasai semua anggota

Pertanyaan umum bisa ditujukan ke siapa saja, dan yang ditanya harus menjawab
sendiri. Pastikan semua anggota bisa menjawab ini:

**Tunjukkan 4 pilar PBO di aplikasi ini.** (satu contoh per pilar sudah cukup)
- Encapsulation: atribut `Barang` private; `setTahap()` menolak nilai di luar 0–3.
- Inheritance: `BarangHilang extends Barang`.
- Polymorphism: `JendelaUtama.buka()` memanggil `segarkan()` milik halaman mana pun.
- Abstraction: `abstract class Halaman` dengan method abstract `buatIsi()`.

**Kenapa ada 9 file di folder halaman padahal halamannya 6?**
6 file adalah halaman. 3 lainnya pendukung: `Halaman` dan `HalamanFormLaporan`
adalah class induk abstract, dan `JendelaUtama` adalah bingkai jendela.

**Data disimpan di mana?**
Di `ArrayList` dalam `DaftarBarang`, hanya di memori. Data hilang saat aplikasi ditutup.

**Kenapa JavaFX Controls tanpa FXML?**
Ketentuan tugas memperbolehkan keduanya. Dengan Controls saja, satu halaman
cukup satu file Java, tidak perlu bolak-balik ke file `.fxml`.

**Apa itu lambda, misalnya `event -> simpan()`?**
Cara singkat menulis "kode yang dijalankan nanti". Di `setOnAction`, artinya:
saat tombol diklik, jalankan `simpan()`.

**Apa itu `@Override`?**
Penanda bahwa method ini menimpa method milik class induk. Kalau namanya salah
ketik, compiler langsung memberi error.

**Kenapa model dipisah dari halaman?**
Supaya aturan (boleh dicocokkan atau tidak) ada di satu tempat. Halaman hanya
mengurus tampilan: membaca isian, memanggil model, menampilkan hasil.

---

## Checklist sebelum presentasi

- [ ] Isi nama anggota di tabel paling atas file ini dan di `README.md`
- [ ] Setiap anggota sudah membaca kode file-nya sendiri dari atas sampai bawah
- [ ] Latihan demo sekali penuh dengan urutan di atas, lalu cocokkan angka akhir di Beranda
- [ ] Setiap anggota bisa menjawab bagian "Wajib dikuasai semua anggota" tanpa melihat catatan
- [ ] Coba saling tanya: Anggota 1 bertanya ke Anggota 2, 2 ke 3, 3 ke 1
- [ ] Jalankan ulang aplikasi tepat sebelum presentasi supaya data kembali ke awal
