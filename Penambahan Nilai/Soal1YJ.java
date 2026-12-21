// impor Scanner agar program bisa membaca input dari keyboard
import java.util.Scanner;

public class Soal1YJ {

    // method main adalah titik awal program dijalankan
    public static void main(String[] args) {

        // objek Scanner untuk menerima input dari pengguna
        Scanner input = new Scanner(System.in);

        // kode warna ANSI RGB untuk menyorot bagian penting di terminal
        String RESET = "\u001B[0m";
        String WARNA_JUDUL = "\u001B[38;2;255;193;7m";
        String WARNA_HASIL = "\u001B[38;2;105;240;174m";
        String WARNA_ERROR = "\u001B[38;2;255;82;82m";

        // inialisasi harga kopi, teh, dan batas diskon
        int HARGA_KOPI = 5000;
        int HARGA_TEH = 3000;
        int BATAS_DISKON = 50000;

        // judul
        System.out.println(WARNA_JUDUL + "=====================================================" + RESET);
        System.out.println(WARNA_JUDUL + "               WARUNG KOPI BU SARI" + RESET);
        System.out.println(WARNA_JUDUL + "=====================================================" + RESET);
        System.out.println("Harga kopi      : Rp" + HARGA_KOPI + " / gelas");
        System.out.println("Harga teh       : Rp" + HARGA_TEH + " / gelas");
        System.out.println("Diskon 10% untuk belanja minimal Rp" + BATAS_DISKON);
        System.out.println("-----------------------------------------------------");

        //input orderan
        System.out.print("Jumlah kopi     : ");
        int jumlahKopi = input.nextInt();
     
        System.out.print("Jumlah teh      : ");
        int jumlahTeh = input.nextInt();

        // jumlah gelas tidak boleh negatif karena tidak masuk akal
        if (jumlahKopi < 0 || jumlahTeh < 0) {
            System.out.println(WARNA_ERROR + "Jumlah gelas tidak boleh negatif." + RESET);
            return;
        }

        // perhitungan total harga dari jumlah kopi dan teh dikalikan harga kopi dan teh
        int totalHarga = (HARGA_KOPI * jumlahKopi) + (HARGA_TEH * jumlahTeh);
        int diskon = 0;

        // mengecek apakah total harga mencapai batas minimal untuk mendapat diskon
        if (totalHarga >= BATAS_DISKON) {
            diskon = totalHarga * 10 / 100;
        }

        // total bayar didapatkan dari total harga dikurangi diskon
        int totalBayar = totalHarga - diskon;

        System.out.println("Total harga     : Rp" + totalHarga);
        System.out.println("Diskon          : Rp" + diskon);
        System.out.println(WARNA_HASIL + "Total bayar     : Rp" + totalBayar + RESET);

        input.close();
    }
}