
package id.ac.upb.asetpinjam.jadwal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/**
 * Jadwal peminjaman di memori.
 *
 * Minggu 7: bentrok, semuaUrutMulai, perAset, hapus.
 * Minggu 9: ajukan (melempar exception).
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /** Mengecek bentrok untuk aset yang sama. */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman lama : daftar) {
            if (lama.getStatus() == StatusPeminjaman.DITOLAK
                    || lama.getStatus() == StatusPeminjaman.DIBATALKAN) {
                continue;
            }

            if (lama.getAset().getKode().equals(baru.getAset().getKode())
                    && baru.getMulai().isBefore(lama.getSelesai())
                    && lama.getMulai().isBefore(baru.getSelesai())) {
                return true;
            }
        }

        return false;
    }

    /** Mengurutkan semua peminjaman berdasarkan waktu mulai. */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Mengelompokkan peminjaman berdasarkan kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new HashMap<>();

        for (Peminjaman p : daftar) {
            String kode = p.getAset().getKode();
            hasil.computeIfAbsent(kode, k -> new ArrayList<>()).add(p);
        }

        return hasil;
    }

    /** Menghapus peminjaman berdasarkan ID. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /** Mengajukan peminjaman setelah memeriksa bentrok dan kuota. */
    public void ajukan(Peminjaman baru) {

        if (bentrok(baru)) {
            throw new PeminjamanBentrokException(
                    baru.getAset().getKode()
            );
        }

        if (baru.getAset().getJenis() == JenisAset.LAPTOP) {
            String idPeminjam = baru.getPeminjam().id();

            long jumlahLaptopAktif = daftar.stream()
                    .filter(p -> p.getPeminjam().id().equals(idPeminjam))
                    .filter(p -> p.getAset().getJenis() == JenisAset.LAPTOP)
                    .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI
                            || p.getStatus() == StatusPeminjaman.DIPINJAM)
                    .count();

            if (jumlahLaptopAktif >= kuotaLaptop) {
                throw new KuotaHabisException(
                        idPeminjam,
                        kuotaLaptop
                );
            }
        }

        daftar.add(baru);
    }
}
