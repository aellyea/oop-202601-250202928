package id.ac.upb.asetpinjam.exception;

public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(String statusAsal, String statusTujuan) {
        super("Perubahan status dari " + statusAsal
                + " ke " + statusTujuan + " tidak diperbolehkan");
    }
}