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

## A-03: perhitungan kuota peminjaman laptop

- Pertanyaan: Apakah peminjaman berstatus DIAJUKAN ikut dihitung dalam kuota laptop?

- Keputusan: Tidak. Kuota hanya menghitung peminjaman berstatus DISETUJUI dan DIPINJAM.

- Alasan: Peminjaman yang masih diajukan belum mendapatkan persetujuan sehingga belum menggunakan kuota.

- Dampak ke kode: Metode ajukan() pada kelas JadwalPeminjaman hanya menghitung peminjaman aktif milik peminjam yang sama.

- Tes yang membuktikan: Pengujian kuota laptop pada Minggu09ExceptionTest.

## A-04: status peminjaman yang menempati jadwal

- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih dianggap menempati jadwal?

- Keputusan: Tidak. Kedua status tersebut tidak lagi dianggap menempati jadwal.

- Alasan: Peminjaman yang ditolak atau dibatalkan sudah tidak aktif sehingga aset dapat digunakan untuk peminjaman lain.

- Dampak ke kode: Metode bentrok() pada kelas JadwalPeminjaman mengabaikan peminjaman berstatus DITOLAK dan DIBATALKAN.

-Tes yang membuktikan: Pengujian bentrok jadwal pada Minggu09ExceptionTest.