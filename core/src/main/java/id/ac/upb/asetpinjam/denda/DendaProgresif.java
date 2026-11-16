
package id.ac.upb.asetpinjam.denda;

import id.ac.upb.asetpinjam.kontrak.AturanDenda;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 5: denda yang makin berat bila makin lama terlambat.
 *
 * <p>Rumus progresif: denda flat ditambah 10% per hari keterlambatan.
 */
public class DendaProgresif implements AturanDenda {

    @Override
    public long hitung(Aset aset, int hariTerlambat) {
        if (hariTerlambat <= 0) {
            return 0;
        }

        long dendaFlat = aset.hitungDenda(hariTerlambat);
        long tambahan = dendaFlat * hariTerlambat / 10;

        return dendaFlat + tambahan;
    }
}
