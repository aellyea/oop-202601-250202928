# Prinsip SOLID pada Aset-Pinjam

## 1. Open/Closed Principle (OCP)

Kelas Terkait: kontrak/AturanDenda, denda/Dendaflat, dan denda/DendaProgresif

Penjelasan Penerapan: Mekanisme peritungan denda pada sistem disalurkan melalui interface AturanDenda dan diimplementasikan secara terpisah oleh kelas DendaFlat dan DendaProgresif. Jika dibutuhkan skema perhitungan baru, cukup membuat kelas baru yang diimplementasikan dengan AturanDenda

Dampak Pelanggaran: Logika Perhitungan akan menumpuk dalam satu method dengan percabangan if-else atau switch yang panjang, serta setiap penambahan menimbulkan bug dengan resiko tinggi sehingga harus mengubah kode lama.

## 2. Single Responsibility Principle (SRP)

Kelas Terkait: dao/JdbcPeminjamanDAO (bergantung pada interface AsetDAO) dan denda/LayananDenda

Penjelasan Penerapan: JdbcPeminjamanDAO & LayananDenda menerima abstraksi lewat konstruktor dan membuat implementasi konkret sendiri. Jadi dependasinya mengarah ke abstraksi dan gampang diganti


Dampak Pelanggaran: Kelas terikat dengan implementasi konkret, membuat unit testing sulit karena permasalahan pada dependasi dan harus menyambung ke database asli