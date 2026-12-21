# PBOL_PenambahanNilai_251402001_Yessica-Jaklin

Tugas praktikum **Pemrograman Berorientasi Objek Lanjutan** (pertemuan Penambahan Nilai) menggunakan bahasa Java.

| | |
|---|---|
| **Nama** | Yessica Jaklin |
| **NIM** | 251402001 |

## Daftar Isi

- [Cara Menjalankan](#cara-menjalankan)
- [Soal 1 - Warung Kopi Bu Sari](#soal-1---warung-kopi-bu-sari)
- [Soal 2 - Nilai Kuis Andi](#soal-2---nilai-kuis-andi)
- [Soal 3 - Parkir Kampus](#soal-3---parkir-kampus)
- [Tambahan di Luar Ketentuan](#tambahan-di-luar-ketentuan)

## Cara Menjalankan

Pastikan JDK sudah terpasang, lalu buka terminal di folder repository ini.

```bash
# Kompilasi semua file
javac *.java

# Jalankan masing-masing soal
java Soal1
java Soal2
java Soal3
```

---

## Soal 1 - Warung Kopi Bu Sari

**File:** `Soal1.java` | **Topik:** variabel, input, operasi aritmatika, if-else

Bu Sari punya warung kopi kecil di depan kampus. Satu gelas kopi dijual Rp5.000 dan satu gelas teh dijual Rp3.000. Bantu Bu Sari membuat program kasir sederhana.

- Program meminta pengguna memasukkan jumlah kopi dan jumlah teh yang dibeli (gunakan Scanner).
- Hitung total harga dari harga satuan dikali jumlah gelas.
- Jika total harga minimal Rp50.000, pembeli mendapat diskon 10%. Jika kurang dari itu, tidak ada diskon.
- Tampilkan total harga, jumlah diskon, dan total yang harus dibayar.
---

## Soal 2 - Nilai Kuis Andi

**File:** `Soal2.java` | **Topik:** array, perulangan for, if-else

Andi baru selesai mengikuti 5 kuis praktikum dan ingin tahu apakah ia lulus. Nilai kuisnya adalah: 70, 85, 90, 60, 75. Bantu Andi menghitungnya.

- Simpan kelima nilai tersebut dalam sebuah array.
- Gunakan perulangan for untuk menjumlahkan semua nilai, lalu hitung rata-ratanya.
- Cari juga nilai tertinggi dan nilai terendah dari array tersebut.
- Jika rata-rata minimal 70, tampilkan status Lulus. Jika kurang, tampilkan Remedial.
---

## Soal 3 - Parkir Kampus

**File:** `Soal3.java` | **Topik:** method, parameter dan return, if-else

Pak Joko adalah petugas parkir di kampus. Tarif parkir motor: jam pertama Rp3.000, setiap jam berikutnya Rp2.000, dan biaya maksimal Rp15.000 per hari. Bantu Pak Joko menghitung biaya parkir dengan method.

- Buat sebuah method `hitungBiaya(int jam)` yang mengembalikan (return) biaya parkir sesuai tarif di atas.
- Di method `main`, panggil method tersebut untuk tiga motor yang parkir selama 1 jam, 4 jam, dan 10 jam.
- Tampilkan biaya parkir setiap motor, lalu tampilkan juga total pendapatan dari ketiganya.
- Method tidak boleh disalin tiga kali. Method harus dipanggil berulang dengan jam yang berbeda.
---

- Soal 1: validasi agar jumlah gelas tidak boleh negatif.
- Soal 3: biaya 0 jika durasi parkir nol atau negatif.
- Setiap baris kode diberi komentar logika di atasnya.
