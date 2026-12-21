public class Soal3YJ {
    
    // method hitungBiaya dibuat static agar bisa dipanggil langsung dari main tanpa membuat objek
    static int hitungBiaya(int jam) {
        
        // inialisasi tarif jam pertama, jam berikutnya, dan biaya maksimal
        int tarifJamPertama = 3000;
        int tarifJamBerikutnya = 2000;
        int biayaMaksimal = 15000;

        // validasi: durasi parkir nol atau negatif tidak masuk akal sehingga biayanya 0
        if (jam <= 0) {
            return 0;
        }

        // biaya awal adalah tarif jam pertama, yang pasti dikenakan untuk setiap motor
        int biaya = tarifJamPertama;

        // jam berikutnya dikenakan tarif tambahan hanya jika parkir lebih dari 1 jam
        if (jam > 1) {
            
            // jumlah jam tambahan dikali tarif per jam berikutnya lalu ditambahkan ke biaya
            biaya += (jam - 1) * tarifJamBerikutnya;
        }

        // jika biaya melewati batas maksimal harian, biaya harus dibatasi
        if (biaya > biayaMaksimal) {
            // biaya dikunci pada batas maksimal per hari
            biaya = biayaMaksimal;
        }

        // mengembalikan biaya akhir ke pemanggil method
        return biaya;
    }

    public static void main(String[] args) {

        // kode warna ANSI RGB untuk menyorot bagian penting di terminal
        String RESET = "\u001B[0m";
        String WARNA_JUDUL = "\u001B[38;2;255;167;38m";
        String WARNA_TOTAL = "\u001B[38;2;105;240;174m";
        
        // durasi parkir tiga motor disimpan dalam array agar method bisa dipanggil berulang lewat perulangan
        int[] durasi = {1, 4, 10};
        
        
        System.out.println(WARNA_JUDUL + "===============================================" + RESET);
        System.out.println(WARNA_JUDUL + "           PARKIR KAMPUS PAK JOKO" + RESET);
        System.out.println(WARNA_JUDUL + "===============================================" + RESET);
        System.out.println("Tarif jam pertama       : Rp3000");
        System.out.println("Tarif jam berikutnya    : Rp2000 / jam");
        System.out.println("Biaya maksimal          : Rp15000 / hari");
        System.out.println("Jumlah motor            : " + durasi.length);
        System.out.print("Lama parkir             : ");

        // for untuk mencetak durasi parkir setiap motor yang diketahui
        for (int i = 0; i < durasi.length; i++) {
            // mencetak durasi pada indeks ke-i beserta satuan jam di baris yang sama
            System.out.print(durasi[i] + " jam");
            // jika bukan durasi terakhir, tambahkan koma sebagai pemisah antar durasi
            if (i < durasi.length - 1) {
                System.out.print(", ");
            }
        }
        
        System.out.println();
        System.out.println("------------------------------------------------");

        // variabel penampung total pendapatan, dimulai dari 0
        int totalPendapatan = 0;

        // for memproses satu motor pada setiap putaran
        for (int i = 0; i < durasi.length; i++) {
            // memanggil method yang sama dengan jam berbeda, bukan menyalin method tiga kali
            int biaya = hitungBiaya(durasi[i]);
            // menampilkan nomor motor (indeks + 1), durasi parkir, dan biayanya
            System.out.println("Motor " + (i + 1) + " (" + durasi[i] + " jam) : Rp" + biaya);
            // menambahkan biaya motor ini ke total pendapatan
            totalPendapatan += biaya;
        }

        System.out.println(WARNA_TOTAL + "Total pendapatan : Rp" + totalPendapatan + RESET);
    }
}