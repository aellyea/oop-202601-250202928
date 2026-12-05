# Catatan Minggu 06: UML dan Solid

## Yang saya kerjakan
Minggu ini, Saya menyusun Class Diagram untuk menggambarkan struktur kelas, atribut, ethod, dan juga hubungan antarkelas. Lalu, saya mempelajari Sequence Diagram untuk menggambarkan alur pengajuan peminjaman, seperti pada di skenario berhasil maupun yang belum berhasil.

## Keputusan desain
1. Titik masuk pengajuan

     Alur pengajuan berpusat pada method ajukan() di kelas JadwalPeminjaman

2. Hubungan JadwalPeminjaman dengan peminjaman dan KatalogAset dengan Aset menggunakan aggregation karena objek dapat dibuat dan digunakan secara terpisah

3. Penarapan SOLID

   OCP diterapkan pada AturanDenda, DendaFlat, dan DendaProgresif agar aturan denda baru dapat ditambahkan tanpa mengubah aturan dan DIP diterapkan pada JdbcPeminjamanDAO dan LayananDenda menggunakan pemberian menggunakan constructor

4. Sequence Diagram

   Dibuat berdasarkan Javadoc

## Kendala

Saya sempat kesulitan menyusun alur sequence diagram dan memahami antarkelas, setelah dicoba akhirnya tidak kesulitan lagi


## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: Panduan Kerangka Class Diagram, Sequence Diagram
- Prompt utama: Meminta bantuan dan penyusunan alur pengajuan peminjaman
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada
- Satu hal yang saya pahami lebih baik sekarang: Memahami perbedaan aggregation dan composition dan manfaat penggunaan constructor.
