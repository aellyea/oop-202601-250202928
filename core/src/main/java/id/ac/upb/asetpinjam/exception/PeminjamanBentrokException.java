package id.ac.upb.asetpinjam.exception;

public class PeminjamanBentrokException extends AsetPinjamException {

    public PeminjamanBentrokException(String kodeAset) {
        super("Peminjaman bentrok pada aset dengan kode: " + kodeAset);
    }
}