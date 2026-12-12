# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya.
- Alasan: Kedua peminjaman tidak menggunakan aset pada waktu bersamaan dan berjanjian karena peminjaman pertama sudah selesai ketika peminjaman berikutnya dimulai lagi.
- Dampak ke kode: metode 'bentrok' pada kelas "JadwalPeminjaman' menggunakan perbandingan waktu untuk memeriksa.
- Tes yang membuktikan: `selesaiSamaDenganMulai_tidakBentrok()` dan `mulaiSamaDenganSelesai_arahSebaliknya_tidakBentrok()` pada `BatasBentrokTest`.

## A-02: perhitungan denda keterlambatan
- Pertanyaan: Bagaimana menentukan besarnya denda ketika peminjaman melewati batas waktu?
- Keputusan: Menggunakan denda dasar yang bertambah sebesar 10% dari denda dasar untuk setiap hari keterlambatan.
- Alasan: Perhitungan ini membuat total denda menyesuaikan lamanya keterlambatan peminjaman.
- Dampak ke kode: Kelas `DendaProgresif` menghitung tambahan denda berdasarkan jumlah hari keterlambatan. Jika tidak ada keterlambatan, hasil perhitungan adalah 0.
- Tes yang membuktikan: Pengujian denda pada `Minggu05AbstraksiTest`.