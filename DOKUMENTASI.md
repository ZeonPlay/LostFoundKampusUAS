# Dokumentasi Lost and Found Kampus

Penjelasan kode aplikasi, dari gambaran besar sampai isi setiap halaman.
Pembagian siapa menjelaskan apa saat presentasi ada di
[PEMBAGIAN_PRESENTASI.md](PEMBAGIAN_PRESENTASI.md).

## Daftar isi

1. [Aplikasi ini untuk apa](#1-aplikasi-ini-untuk-apa)
2. [Cara menjalankan](#2-cara-menjalankan)
3. [Isi folder](#3-isi-folder)
4. [Enam halaman, sembilan file](#4-enam-halaman-sembilan-file)
5. [Apa yang terjadi saat aplikasi dibuka](#5-apa-yang-terjadi-saat-aplikasi-dibuka)
6. [Model: data dan aturan](#6-model-data-dan-aturan)
7. [Halaman dan JendelaUtama](#7-halaman-dan-jendelautama)
8. [Isi setiap halaman](#8-isi-setiap-halaman)
9. [Pesan dan gaya.css](#9-pesan-dan-gayacss)
10. [4 Pilar PBO](#10-4-pilar-pbo)
11. [Istilah yang sering muncul](#11-istilah-yang-sering-muncul)

---

## 1. Aplikasi ini untuk apa

Petugas kampus mencatat dua jenis laporan:

- **Barang hilang**, dari orang yang kehilangan barang.
- **Barang temuan**, dari orang yang menemukan barang.

Kalau sebuah barang temuan sepertinya sama dengan barang yang dilaporkan hilang,
petugas **mencocokkan** keduanya. Setelah pemilik datang dan menunjukkan identitas,
petugas mencatat **serah terima**. Laporan hilang juga bisa **ditutup** kalau
pemiliknya menemukan barangnya sendiri.

Data hanya disimpan di memori (ArrayList). Begitu aplikasi ditutup, data yang
diketik hilang dan aplikasi kembali ke 7 laporan contoh.

---

## 2. Cara menjalankan

Butuh JDK 24 atau lebih baru. Maven sudah ada di NetBeans, dan JavaFX diunduh otomatis.

- **NetBeans:** buka project lalu tekan **Run** (F6).
- **Terminal:** `mvn javafx:run`

NetBeans menjalankan `Launcher.java`, bukan `Main.java`. JavaFX tidak mau
dijalankan langsung dari class yang `extends Application` kalau library-nya
dimuat seperti library biasa, jadi `Launcher` menjadi perantara yang memanggil `Main`.

---

## 3. Isi folder

```
src/main/java/lostfoundkampus/
├── Main.java                  titik awal aplikasi
├── Launcher.java              perantara untuk tombol Run di NetBeans
│
├── model/                     DATA & ATURAN (tidak memakai JavaFX)
│   ├── Barang.java            induk semua laporan (abstract)
│   ├── BarangHilang.java      laporan barang hilang
│   ├── BarangTemuan.java      laporan barang temuan
│   ├── DaftarBarang.java      tempat menyimpan & mencari laporan
│   ├── ProsesLaporan.java     aturan cocokkan, serah terima, batal, tutup
│   ├── LaporanException.java  dilempar kalau sebuah proses ditolak
│   └── DataContoh.java        7 laporan contoh untuk demo
│
├── halaman/                   TAMPILAN (JavaFX)
│   ├── Halaman.java           induk semua halaman (abstract)
│   ├── JendelaUtama.java      menu kiri + area halaman
│   ├── HalamanBeranda.java          halaman 1
│   ├── HalamanDaftarLaporan.java    halaman 2
│   ├── HalamanFormLaporan.java      induk halaman 3 & 4 (abstract)
│   ├── HalamanLaporHilang.java      halaman 3
│   ├── HalamanLaporTemuan.java      halaman 4
│   ├── HalamanPencocokan.java       halaman 5
│   └── HalamanSerahTerima.java      halaman 6
│
└── util/
    └── Pesan.java             pop-up info, peringatan, dan konfirmasi

src/main/resources/lostfoundkampus/gaya.css   warna dan gaya tampilan
```

Folder `model/` tidak meng-import JavaFX sama sekali. Aturan bisnis (boleh
dicocokkan atau tidak, kapan serah terima ditolak) semuanya ada di model.
Halaman hanya membaca isian, memanggil model, lalu menampilkan hasilnya.

---

## 4. Enam halaman, sembilan file

Folder `halaman/` berisi **9 file**, tapi yang muncul sebagai layar hanya **6**.
Setiap layar adalah satu menu di sidebar.

| # | Menu | File | Anggota |
|---|---|---|---|
| 1 | Beranda | `HalamanBeranda.java` | 1 |
| 2 | Daftar Laporan | `HalamanDaftarLaporan.java` | 1 |
| 3 | Lapor Barang Hilang | `HalamanLaporHilang.java` | 2 |
| 4 | Lapor Barang Temuan | `HalamanLaporTemuan.java` | 2 |
| 5 | Pencocokan | `HalamanPencocokan.java` | 3 |
| 6 | Serah Terima | `HalamanSerahTerima.java` | 3 |

Tiga file lainnya tidak pernah tampil sebagai layar sendiri:

| File | Gunanya |
|---|---|
| `Halaman.java` | Induk `abstract` untuk keenam halaman |
| `HalamanFormLaporan.java` | Induk `abstract` khusus untuk halaman 3 dan 4 |
| `JendelaUtama.java` | Bingkai jendela: menu kiri dan area tengah |

```
Halaman (abstract)
 ├── HalamanBeranda              ← halaman 1
 ├── HalamanDaftarLaporan        ← halaman 2
 ├── HalamanFormLaporan (abstract)
 │     ├── HalamanLaporHilang    ← halaman 3
 │     └── HalamanLaporTemuan    ← halaman 4
 ├── HalamanPencocokan           ← halaman 5
 └── HalamanSerahTerima          ← halaman 6

JendelaUtama  →  menampilkan objek-objek Halaman di atas
```

Class `abstract` tidak bisa di-`new`, jadi tidak mungkin menjadi layar.
Di `Main.java` hanya 6 class halaman yang di-`new`.

---

## 5. Apa yang terjadi saat aplikasi dibuka

Semua dimulai di `Main.start()`, dalam 4 langkah:

```java
// 1. Siapkan data
DaftarBarang daftar = new DaftarBarang();
DataContoh.isi(daftar);
ProsesLaporan proses = new ProsesLaporan(daftar);

// 2. Buat keenam halaman
HalamanBeranda beranda = new HalamanBeranda(daftar);
...

// 3. Susun menu, lalu buka Beranda
JendelaUtama jendela = new JendelaUtama();
jendela.tambahKelompok("Utama", beranda, daftarLaporan);
jendela.tambahKelompok("Lapor", laporHilang, laporTemuan);
jendela.tambahKelompok("Proses", pencocokan, serahTerima);
jendela.buka(beranda);

// 4. Tampilkan jendela dengan gaya.css
```

Tiga hal yang perlu dipahami:

- **Hanya ada satu `DaftarBarang`.** Objek yang sama diberikan ke semua halaman.
  Laporan yang disimpan di Lapor Hilang langsung terlihat di Daftar Laporan,
  karena keduanya membaca list yang sama.
- **Setiap halaman dibuat sekali saja**, lalu dipakai ulang setiap kali menunya
  diklik. Isian form yang belum disimpan tetap ada saat kembali ke halaman itu.
- **Setiap kali menu diklik**, `JendelaUtama.buka()` mengambil tampilan halaman
  itu, memanggil `segarkan()` supaya datanya terbaru, lalu menampilkannya di tengah.

Semua tombol aksi di aplikasi mengikuti pola yang sama. Contohnya tombol Cocokkan:

```
Klik tombol
  → halaman mengambil baris yang dipilih di tabel
  → memanggil proses.cocokkan(...)            (model)
       ├─ ditolak  → model melempar LaporanException
       │             → halaman menangkapnya (catch) → pop-up peringatan
       └─ berhasil → status kedua laporan berubah
                    → halaman memanggil segarkan() → pop-up berhasil
```

---

## 6. Model: data dan aturan

### 6.1 Barang (abstract)

Induk dari semua laporan.

| Atribut | Keterangan |
|---|---|
| `id` | Nomor unik dari `DaftarBarang.buatId()` |
| `nama`, `deskripsi`, `lokasi` | Data barang |
| `tanggal` | Otomatis hari ini |
| `tahap` | Status laporan dalam bentuk angka (lihat tabel di bawah) |
| `idTerkait` | ID laporan pasangannya, 0 kalau belum ada |

Semua atribut `private`. Yang punya setter hanya `tahap` dan `idTerkait`,
karena hanya dua itu yang boleh berubah setelah laporan dibuat. Setter-nya
menolak nilai yang tidak masuk akal, misalnya `setTahap(9)` diabaikan.

**Tahap laporan:**

| Konstanta | Nilai | Arti |
|---|---|---|
| `TAHAP_AKTIF` | 0 | Baru dilaporkan, belum ada pasangan |
| `TAHAP_COCOK` | 1 | Sudah dicocokkan, menunggu serah terima |
| `TAHAP_SELESAI` | 2 | Barang sudah dikembalikan |
| `TAHAP_DITUTUP` | 3 | Laporan hilang ditutup, ditemukan sendiri |

```
           cocokkan()            serahTerima()
  AKTIF  ────────────►  COCOK  ──────────────►  SELESAI
    ▲                     │
    └─────────────────────┘
      batalkanKecocokan()

  AKTIF  ────────────►  DITUTUP        (hanya laporan hilang)
      tutupLaporanHilang()
```

**Method penting:**

- `getJenis()`: **abstract**, isinya ditentukan class anak ("HILANG" / "TEMUAN").
- `getStatus()`: mengubah angka tahap menjadi tulisan. Tulisannya diambil dari
  `getLabelAktif()`, `getLabelSelesai()`, dan seterusnya, yang di-override class
  anak. Karena itu laporan hilang yang aktif tertulis "Belum Ditemukan", sedangkan
  temuan yang aktif tertulis "Menunggu Pemilik".
- `getDetail()`: teks lengkap untuk kotak detail. Class anak menambah datanya
  sendiri dengan `super.getDetail() + ...`.

### 6.2 BarangHilang dan BarangTemuan

| | BarangHilang | BarangTemuan |
|---|---|---|
| Data tambahan | `namaPelapor`, `kontakPelapor` | `namaPenemu`, `lokasiPenyimpanan` |
| `getJenis()` | "HILANG" | "TEMUAN" |
| Status saat AKTIF | Belum Ditemukan | Menunggu Pemilik |
| Status saat COCOK | Ada Kecocokan (bawaan Barang) | Ada Kecocokan (bawaan Barang) |
| Status saat SELESAI | Sudah Diterima | Sudah Diserahkan |
| Status saat DITUTUP | Ditemukan Sendiri | (tidak pernah terjadi) |

Keduanya punya konstanta `JENIS`, misalnya `BarangHilang.JENIS = "HILANG"`,
supaya tulisan "HILANG" tidak diketik ulang di banyak tempat.

### 6.3 DaftarBarang

Menyimpan semua laporan di `ArrayList<Barang>`. List-nya bertipe `Barang`,
tapi isinya campuran `BarangHilang` dan `BarangTemuan`.

| Method | Dipakai di | Gunanya |
|---|---|---|
| `buatId()` | Form laporan | ID baru: 1, 2, 3, ... |
| `tambah(barang)` | Form laporan | Menyimpan laporan |
| `jumlah()` | Beranda, Daftar Laporan | Jumlah semua laporan |
| `cari(kataKunci, jenis)` | Daftar Laporan | Cari di nama, deskripsi, lokasi |
| `cariById(id)` | Pencocokan, Serah Terima, ProsesLaporan | Ambil satu laporan, `null` kalau tidak ada |
| `cariTahap(jenis, tahap)` | Pencocokan, Serah Terima | Contoh: semua TEMUAN yang COCOK |
| `hitung(jenis, tahap)` | Beranda | Jumlah hasil `cariTahap` |
| `terbaru(jumlahMaksimal)` | Beranda | Laporan terakhir, terbaru di atas |

### 6.4 ProsesLaporan

Semua aturan ada di sini. Setiap method mengecek dulu, lalu melempar
`LaporanException` kalau aturannya dilanggar.

| Method | Ditolak kalau | Kalau berhasil |
|---|---|---|
| `cocokkan(idTemuan, idHilang)` | ID tidak ada; jenisnya salah; salah satu tidak AKTIF | Keduanya COCOK, saling menyimpan ID pasangan |
| `serahTerima(id)` | ID tidak ada; belum COCOK; data pasangan rusak | Keduanya SELESAI |
| `batalkanKecocokan(id)` | ID tidak ada; tidak sedang COCOK | Keduanya kembali AKTIF tanpa pasangan |
| `tutupLaporanHilang(id)` | ID tidak ada; bukan laporan hilang; tidak AKTIF | Laporan jadi DITUTUP |

Method `private ambilLaporan(id)` mengambil laporan sekaligus melempar
exception kalau ID-nya tidak ada. Dengan begitu keempat method di atas tidak
perlu mengecek `null` satu per satu.

### 6.5 LaporanException

`class LaporanException extends Exception`. Pesannya ditulis dalam bahasa
biasa, jadi halaman cukup menampilkan `e.getMessage()` di pop-up.

Karena mewarisi `Exception`, Java **memaksa** setiap pemanggil menulis
`try-catch`. Tidak ada penolakan yang bisa lupa ditangani.

### 6.6 DataContoh

Mengisi 7 laporan saat aplikasi dibuka:

| ID | Jenis | Barang | Keadaan |
|---|---|---|---|
| 1 | Hilang | Dompet hitam (Rina) | SELESAI, pasangan ID 2 |
| 2 | Temuan | Dompet kulit hitam (Andi) | SELESAI, pasangan ID 1 |
| 3 | Hilang | Kunci motor (Dimas) | AKTIF |
| 4 | Temuan | Tumbler biru (Sari) | AKTIF |
| 5 | Hilang | Kalkulator Casio fx-991 (Putri) | COCOK, pasangan ID 6 |
| 6 | Temuan | Kalkulator Casio (Bayu) | COCOK, pasangan ID 5 |
| 7 | Hilang | Flashdisk 32GB (Fajar) | AKTIF |

Pencocokan dan serah terima contoh dilakukan lewat `ProsesLaporan`, jadi data
contoh juga mengikuti aturan yang sama dengan aplikasi.

---

## 7. Halaman dan JendelaUtama

### 7.1 Halaman (abstract)

Induk dari keenam halaman. Isinya:

| Bagian | Jenis | Gunanya |
|---|---|---|
| `judul`, `keterangan`, `daftar` | atribut private | Data dasar setiap halaman |
| `getJudul()`, `getDaftar()` | getter | Dipakai JendelaUtama dan class anak |
| `buatIsi()` | **abstract** | Setiap halaman wajib menyusun isinya sendiri |
| `segarkan()` | biasa, isinya kosong | Halaman yang punya data meng-override-nya |
| `getTampilan()` | biasa | Judul + keterangan + `buatIsi()` |
| `buatTabel(...)`, `tambahKolom(...)`, `isiTabel(...)` | alat bantu | Membuat tabel, diwarisi semua halaman |

**Kenapa `buatIsi()` abstract, tapi `segarkan()` tidak?**
Setiap halaman pasti punya isi, tapi tidak ada isi "bawaan" yang masuk akal,
jadi `buatIsi()` dibuat abstract. Sebaliknya, halaman form tidak perlu memuat
ulang apa pun, jadi `segarkan()` diberi versi kosong yang boleh di-override.

**Kenapa tampilan disusun di `getTampilan()`, bukan di constructor?**
Saat constructor `Halaman` berjalan, komponen milik class anak (tabel, tombol)
belum dibuat. Jadi tampilan baru disusun saat pertama kali diminta, lalu
disimpan di atribut `tampilan` supaya tidak disusun ulang.

**Cara kerja `tambahKolom`:**

```java
tambahKolom(tabel, "Nama Barang", "nama", 160);
```

Parameter ketiga adalah nama atribut. JavaFX (`PropertyValueFactory`) akan
memanggil getter-nya: `"nama"` → `getNama()`, `"status"` → `getStatus()`,
`"namaPenemu"` → `getNamaPenemu()`.

Ada beberapa kolom yang isinya diambil dari laporan pasangan, misalnya nama
pemilik di halaman Serah Terima. Kolom seperti itu tidak bisa memakai
`tambahKolom`, jadi ditulis manual dengan `setCellValueFactory(baris -> ...)`.

**Kenapa `isiTabel` memanggil `refresh()`?**
Setelah dicocokkan, objek laporannya tetap objek yang sama; yang berubah hanya
statusnya. JavaFX tidak tahu isinya berubah, jadi tabel perlu disuruh
menggambar ulang.

### 7.2 JendelaUtama

```java
jendela.tambahKelompok("Lapor", laporHilang, laporTemuan);
jendela.buka(beranda);
```

- `tambahKelompok` menambah label kecil "LAPOR" dan satu tombol menu untuk
  setiap halaman. `Halaman...` artinya boleh diisi berapa pun halaman.
- `buka(halaman)` mengambil tampilan halaman, memanggil `segarkan()`,
  memasangnya di tengah jendela, lalu menandai tombol menunya.

`JendelaUtama` **tidak pernah menyebut** `HalamanBeranda`, `HalamanPencocokan`,
dan seterusnya. Ia hanya mengenal tipe `Halaman`. Halaman ketujuh bisa ditambah
tanpa mengubah class ini sama sekali. Ini contoh polymorphism yang paling jelas.

---

## 8. Isi setiap halaman

### Halaman 1: Beranda

**Tampilan:** 5 kartu angka dan tabel 5 laporan terbaru.

| Kartu | Dihitung dengan |
|---|---|
| Total laporan | `daftar.jumlah()` |
| Barang hilang belum ditemukan | `hitung(HILANG, TAHAP_AKTIF)` |
| Temuan menunggu pemilik | `hitung(TEMUAN, TAHAP_AKTIF)` |
| Menunggu serah terima | `hitung(TEMUAN, TAHAP_COCOK)` |
| Sudah dikembalikan | `hitung(TEMUAN, TAHAP_SELESAI)` |

Dua kartu terakhir hanya menghitung sisi TEMUAN. Satu pasangan = 1 temuan +
1 hilang; kalau dua-duanya dihitung, angkanya dobel.

Semua angka dan isi tabel diisi di `segarkan()`, yang dipanggil setiap kali
menu Beranda diklik. Halaman ini tidak punya tombol aksi.

### Halaman 2: Daftar Laporan

**Tampilan:** kotak cari, pilihan jenis, tombol Cari dan Tampilkan Semua,
tabel, jumlah hasil, kotak detail, dan tombol Tutup Laporan.

| Kejadian | Yang terjadi |
|---|---|
| Klik Cari, tekan Enter, atau ganti jenis | `segarkan()` → `daftar.cari(kataKunci, jenis)` |
| Klik Tampilkan Semua | Kotak cari dikosongkan, jenis kembali "Semua jenis" |
| Pilih baris tabel | *Listener* memanggil `tampilkanDetail()` → `getDetail()` |
| Klik Tutup Laporan | Konfirmasi → `proses.tutupLaporanHilang(id)` |

Tombol Tutup hanya aktif kalau barisnya laporan **hilang** yang masih **aktif**:

```java
boolean bisaDitutup = (laporan instanceof BarangHilang) && laporan.isAktif();
tombolTutup.setDisable(!bisaDitutup);
```

### Halaman 3 & 4: Lapor Barang Hilang dan Lapor Barang Temuan

Keduanya turunan `HalamanFormLaporan`. Form-nya sama-sama 5 kolom dengan cara
simpan yang sama. Yang berbeda hanya:

| | Lapor Hilang | Lapor Temuan |
|---|---|---|
| Label kolom 3 | Perkiraan lokasi hilang | Lokasi ditemukan |
| Label kolom 4 | Nama pelapor | Nama penemu |
| Label kolom 5 | No. HP pelapor | Barang dititipkan di |
| `buatLaporan()` | `new BarangHilang(...)` | `new BarangTemuan(...)` |
| `periksaKeterangan()` | Di-override: cek No. HP | Tidak di-override (selalu lolos) |

**Urutan `simpan()` di `HalamanFormLaporan`:**

1. Ambil isian kelima kolom dan buang spasi di ujungnya (`trim`).
2. Kalau ada yang kosong → peringatan, berhenti.
3. Panggil `periksaKeterangan()`. Kalau hasilnya bukan `null` → peringatan, berhenti.
4. `Barang laporan = buatLaporan(...)`. Objek yang dibuat tergantung halamannya.
5. Simpan ke daftar, kosongkan form, tampilkan "dicatat dengan ID ...".

**Aturan No. HP** (di `HalamanLaporHilang.periksaKeterangan`): spasi dan strip
dibuang dulu, lalu harus diawali `0`, panjangnya 10–13 digit, dan semuanya angka.

Tombol Simpan memakai `setDefaultButton(true)`, jadi menekan Enter sama dengan
menekan Simpan.

### Halaman 5: Pencocokan

**Tampilan:**

1. Dua tabel berdampingan: **temuan AKTIF** di kiri, **hilang AKTIF** di kanan.
2. Tombol **Cocokkan yang Dipilih** dengan ringkasan "Temuan: ... Hilang: ...".
3. Tabel **pasangan** (temuan yang COCOK) dan tombol **Batalkan Pasangan**.

Isi ketiga tabel diambil di `segarkan()` dengan `cariTahap(...)`.

Kedua tabel atas diberi *listener*. Setiap kali pilihan berubah,
`perbaruiPilihan()` menulis barang yang dipilih dan mengaktifkan tombol
Cocokkan **hanya kalau kedua tabel sudah ada pilihannya**.

Satu baris di tabel pasangan = satu laporan **temuan**. Nama barang hilangnya
diambil dari `cariById(temuan.getIdTerkait())`. Satu pasangan cukup tampil satu baris.

### Halaman 6: Serah Terima

**Tampilan:**

1. Tabel **Siap diserahkan** (temuan COCOK): ID, nama barang, tempat disimpan,
   nama pemilik, No. HP pemilik.
2. Tombol **Konfirmasi Serah Terima**.
3. Tabel **Riwayat** (temuan SELESAI): ID, nama barang, penemu, pemilik, status.

Nama dan No. HP pemilik diambil dari laporan hilang pasangannya lewat
`cariPemilik()`. Cast `(BarangHilang)` di method itu aman karena pasangan
laporan temuan pasti laporan hilang.

Sebelum serah terima ada pop-up konfirmasi, karena serah terima **tidak bisa
dibatalkan**: tidak ada method untuk mengembalikan laporan yang sudah SELESAI.

---

## 9. Pesan dan gaya.css

**`util/Pesan.java`** berisi tiga pop-up yang dipakai semua halaman:

| Method | Jenis pop-up |
|---|---|
| `Pesan.info(judul, isi)` | Informasi, misalnya setelah berhasil |
| `Pesan.peringatan(judul, isi)` | Peringatan, misalnya isian kosong atau proses ditolak |
| `Pesan.konfirmasi(judul, isi)` | Tombol OK/Cancel, hasilnya `true` kalau OK |

**`gaya.css`** mengatur warna. Di Java, komponen diberi nama class CSS dengan
`getStyleClass().add("nama")`, lalu gayanya ditulis di file CSS.

| Class CSS | Untuk |
|---|---|
| `.menu`, `.menu-tombol`, `.menu-tombol.aktif` | Sidebar dan tombol menu yang sedang dibuka |
| `.judul-halaman`, `.keterangan-halaman`, `.subjudul` | Judul di setiap halaman |
| `.kartu`, `.kartu-angka` | Kotak putih (kartu Beranda, form) |
| `.tombol-utama` | Tombol aksi utama (hijau) |
| `.table-row-cell:filled:selected` | Baris tabel yang dipilih: hijau tua, teks putih tebal |
| `.pilihan-kosong`, `.pilihan-terisi` | Ringkasan pilihan di Pencocokan |

Warna baris terpilih sengaja diatur sendiri. Bawaan JavaFX mengubahnya menjadi
abu-abu pucat begitu tabel lain diklik, sehingga di halaman Pencocokan pilihan
di tabel pertama hampir tidak terlihat.

---

## 10. 4 Pilar PBO

Di kode, setiap penerapan ditandai komentar huruf besar: `ENCAPSULATION`,
`INHERITANCE`, `POLYMORPHISM`, `ABSTRACTION`. Cari dengan Ctrl+F (satu file)
atau Ctrl+Shift+F di NetBeans (semua file).

### Encapsulation: data dilindungi

- Semua atribut `Barang`, `BarangHilang`, `BarangTemuan`, dan `Halaman` bersifat `private`.
- Dibaca lewat getter. Yang boleh diubah hanya `tahap` dan `idTerkait`, lewat
  setter yang menolak nilai salah:

  ```java
  public void setTahap(int tahapBaru) {
      if (tahapBaru >= TAHAP_AKTIF && tahapBaru <= TAHAP_DITUTUP) {
          this.tahap = tahapBaru;
      }
  }
  ```
- Kolom isian form (`TextField`) juga `private`, jadi halaman lain tidak bisa
  mengubah isi form.

### Inheritance: class anak mewarisi class induk

| Anak | Induk |
|---|---|
| `BarangHilang`, `BarangTemuan` | `Barang` |
| 6 halaman | `Halaman` |
| `HalamanLaporHilang`, `HalamanLaporTemuan` | `HalamanFormLaporan` → `Halaman` (3 tingkat) |
| `LaporanException` | `Exception` (bawaan Java) |
| `Main` | `Application` (bawaan JavaFX) |

Constructor anak memanggil constructor induk dengan `super(...)`, dan method
anak bisa memakai versi induknya dengan `super.getDetail()`.

### Polymorphism: satu pemanggilan, hasilnya tergantung objeknya

| Di mana | Yang dipanggil | Hasilnya berbeda karena |
|---|---|---|
| `JendelaUtama.buka()` | `segarkan()` | Setiap halaman punya versi `segarkan()` sendiri |
| `Halaman.getTampilan()` | `buatIsi()` | Setiap halaman menyusun isinya sendiri |
| `HalamanFormLaporan.simpan()` | `buatLaporan()` | Form hilang membuat `BarangHilang`, form temuan membuat `BarangTemuan` |
| `HalamanFormLaporan.simpan()` | `periksaKeterangan()` | Hanya form hilang yang mengecek No. HP |
| Kolom Status di semua tabel | `getStatus()` | Tulisan berbeda untuk hilang dan temuan |
| Kotak detail Daftar Laporan | `getDetail()` | Detail hilang memuat pelapor, temuan memuat penemu |

Bentuk yang dipakai adalah **overriding**: method dengan nama dan parameter
sama di class anak menimpa milik induk. Anotasi `@Override` memastikan nama
method-nya tidak salah ketik.

### Abstraction: class yang tidak bisa dibuat langsung

| Class abstract | Method abstract | Alasannya |
|---|---|---|
| `Barang` | `getJenis()` | Tidak ada laporan yang "cuma barang" |
| `Halaman` | `buatIsi()` | Tidak ada halaman tanpa isi |
| `HalamanFormLaporan` | `getLabelLokasi()`, `getLabelOrang()`, `getLabelKeterangan()`, `buatLaporan()` | Tidak ada form "laporan umum" |

`new Barang(...)` akan error saat compile. Class anak yang lupa mengisi method
abstract juga tidak bisa di-compile.

---

## 11. Istilah yang sering muncul

| Istilah | Arti singkat |
|---|---|
| `Stage` | Jendela aplikasi |
| `Scene` | Isi jendela, tempat CSS dipasang |
| `VBox` / `HBox` | Wadah yang menyusun isinya ke bawah / ke samping |
| `BorderPane` | Wadah dengan bagian kiri, tengah, dst. (dipakai `JendelaUtama`) |
| `GridPane` | Wadah berbentuk baris dan kolom (dipakai form) |
| `TableView` / `TableColumn` | Tabel dan kolomnya |
| `PropertyValueFactory` | Mengisi kolom tabel dengan memanggil getter berdasarkan nama atribut |
| `setOnAction(event -> ...)` | Kode yang dijalankan saat tombol diklik |
| listener (`addListener`) | Kode yang dijalankan saat sebuah nilai berubah, misalnya baris terpilih |
| lambda (`event -> ...`) | Cara singkat menulis kode yang dijalankan nanti |
| `instanceof` | Mengecek apakah objek berasal dari class tertentu |
| cast `(BarangHilang) x` | Memperlakukan objek sebagai tipe yang lebih khusus |
| `final` | Nilai atribut tidak bisa diganti setelah diisi |
| `static` | Milik class, dipanggil tanpa `new` (contoh `Pesan.info(...)`) |
| `protected` | Bisa dipakai class itu sendiri dan class anaknya |
| `Halaman...` (varargs) | Parameter yang boleh diisi berapa pun nilai |
| `try-catch` | Menangkap exception supaya aplikasi tidak berhenti |
