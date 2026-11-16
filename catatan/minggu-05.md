# Catatan Minggu 5: Abstraction

## Yang saya kerjakan
Minggu ini saya mengubah class asset menjadi abstract class dan implementasi method bisaDipinjam() berdasarkan status dan kondisi asset dan melakukan pengubahan yang ditunjukan TODO untuk week 5.

## Keputusan desain
1. Saya menggunakan abstact class pada aset karena class itu menjadi class induk yang dibagikan kepada beberapa subclass. Method getjenis() dan hitunDenda() dibuat abstract agar setiap subclass dapat mendapatkan bagian jenis asetnya sesuai dan masing-masing

2. Lalu saya menggunakan interface AturanDenda agar setiap aturan denda memiliki method Hitung() bisa berjalan

3. Terkait perhitungan denda, DendaFlat menggunakan hasil dari aset.hitungDenda() sedangkan untuk DendaProgresif menggunakan rumus denda flat yang ditambah 10% per hari keterlamatan (Jika terlambat 0 hari atau kurang, denda yang diberikan adalah 0)


## Kendala
Kendala saya adalah mencoba memahami perbedaan penggunaan abstarct class serta menentukan rumus tepat untuk perhitungan denda progresif dan saya memastikan ulang perubahan pada class aset agar tidak menyebabkan error pada subclass serta pengujian dari minggu sebelumnya.

## Penggunaan AI
- Alat yang dipakai: Claude, Gemini
- Bagian yang dibantu AI: Membantu mamahami apa itu abstraction, cara mengubah asset class menjadi abstact class dan juga menentukan rumus denda progresif.
- Prompt utama: "Cara implementasi abstraction pada project Aset-Pinjam sesuai dengan ketentuannya"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada, saya hanya menyesuaikan kode dan todo pada struktur project
- Satu hal yang saya pahami lebih baik sekarang:
Abstract class berguna sebagai base class yang objeknya tidak dapat dibentuk langsung, sedangkan Interface berguna untuk menentukan metode yang dapat diimplementasikan oleh class.