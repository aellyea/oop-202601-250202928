# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
Pada minggu ini, saya mengerjakan pengelolaan data peminjaman menggunakan koleksi pada Java. Saya melengkapi beberapa metode pada kelas JadwalPeminjaman, yaitu bentrok, semua urut mulai, per-Asset dan juga hapus. Lalu, membuat pengujian tambahan untuk menentukan aturan batas waktu peminjaman agar jadwal yang berurutan tidak dianggap bentrok

## Keputusan desain
Saya menggunakan list sebagai tempat utama untuk menyimpan data peminjaman. Untuk mengurutkan jadwal, saya menggunakan comparator dan untuk pengelompokan peminjaman berdasarkan kode aset dilakukan menggunakan Map. 

Saya memilih dua peminjaman yang waktunya berurutan, aitu waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya agar tidak bentrok karena tidak ada waktu penggunaan yang bertumpang tindih.

## Kendala
Kendalanya pada saat menentukan kondisi bentrok ketika waktu selesai dan waktu mulai peminjaman memiliki nilai yang sama lalu mengatasinya dengan cara menggunakan perbandingan isBefore() sehingga jadwal yang hanya bersentuhan pada batas waktu tidak dianggap bentrok dan menjalankan pengujian.

## Penggunaan AI
- Alat yang dipakai: Claude, Gemini
- Bagian yang dibantu AI: Implementasi metode bentrok(), semuaUrutMulai(), perAset(), dan hapus() pada kelas JadwalPeminjaman, serta penyusunan pengujian BatasBentrokTest.
- Prompt utama: Bantu untuk pengujian dan juga implementasi metode sesuai ketentuan Week 7
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada
- Satu hal yang saya pahami lebih baik sekarang:
Mulai sedikit memahami List, Map, dan juga Comparator memiliki fungsi yang berbeda dalam mengelola kumpulan data dan cara menentukan di dalam kondisi tumpang tindih saat perbandingan.