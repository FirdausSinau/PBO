public abstract class ValidatorPesanan {
    protected ValidatorPesanan next;

    public void setNext(ValidatorPesanan next) {
        this.next = next;
    }

    public abstract boolean validasi(String jenis, int jumlah);
}
