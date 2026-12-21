public class Soal2YJ {

    // method main adalah titik awal program dijalankan
    public static void main(String[] args) {

        // kode warna ANSI RGB untuk menyorot bagian penting di terminal
        String RESET = "\u001B[0m";
        String WARNA_JUDUL = "\u001B[38;2;100;181;246m";
        String WARNA_LULUS = "\u001B[38;2;105;240;174m";
        String WARNA_REMEDIAL = "\u001B[38;2;255;82;82m";
        
        // nilai kuis Andi disimpan dalam satu array agar mudah diproses dengan perulangan
        int[] nilai = {70, 85, 90, 60, 75};
        
        // batas minimal rata-rata agar dinyatakan lulus
        int BATAS_LULUS = 70;

        // judul
        System.out.println(WARNA_JUDUL + "==========================================" + RESET);
        System.out.println(WARNA_JUDUL + "             NILAI KUIS ANDI" + RESET);
        System.out.println(WARNA_JUDUL + "==========================================" + RESET);
        System.out.println("Jumlah kuis        : " + nilai.length);
        System.out.print("Nilai kuis         : ");

        // for mencetak nilai yang diketahui dari array
        for (int i = 0; i < nilai.length; i++) {
            System.out.print(nilai[i]);
            
            // jika bukan nilai terakhir, tambahkan koma 
            if (i < nilai.length - 1) {
                System.out.print(", ");
            }
        }
        
        System.out.println();
        System.out.println("Syarat lulus       : rata-rata minimal " + BATAS_LULUS);
        System.out.println("------------------------------------------");

        // variabel awal jumlah, nilai tertinggi, dan nilai terendah
        int jumlah = 0;
        int tertinggi = nilai[0];
        int terendah = nilai[0];

        // for menelusuri setiap elemen array dari indeks 0 sampai terakhir
        for (int i = 0; i < nilai.length; i++) {
            
            // nilai pada indeks ke-i ke total jumlah
            jumlah += nilai[i];

            // jika nilai saat ini lebih besar dari tertinggi sementara, berarti ada rekor baru
            if (nilai[i] > tertinggi) {
                tertinggi = nilai[i];
            }

            // jika nilai saat ini lebih kecil dari terendah sementara, berarti ada rekor terendah baru
            if (nilai[i] < terendah) {
                terendah = nilai[i];
            }
        }

        // rata-rata jumlah nilai dibagi jumlah kuis
        double rataRata = (double) jumlah / nilai.length;

        System.out.println("Rata-rata          : " + rataRata);
        System.out.println("Nilai tertinggi    : " + tertinggi);
        System.out.println("Nilai terendah     : " + terendah);

        // menentukan status kelulusan berdasarkan rata-rata dibandingkan batas lulus
        if (rataRata >= BATAS_LULUS) {
            
            // rata-rata mencapai batas, sehingga Andi dinyatakan lulus
            System.out.println(WARNA_LULUS + "Status             : Lulus" + RESET);
        } else {

            // rata-rata di bawah batas, sehingga Andi harus remedial
            System.out.println(WARNA_REMEDIAL + "Status             : Remedial" + RESET);
        }
    }
}