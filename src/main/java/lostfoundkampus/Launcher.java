package lostfoundkampus;

// Class ini yang dijalankan saat tombol Run di NetBeans ditekan.
//
// JavaFX tidak mau dijalankan langsung dari class yang extends Application
// (dalam hal ini Main) kalau library JavaFX-nya dimuat seperti library biasa.
// Jadi Launcher hanya menjadi perantara yang memanggil Main.
public class Launcher {

    public static void main(String[] args) {
        Main.main(args);
    }
}
