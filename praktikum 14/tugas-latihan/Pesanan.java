public class Pesanan {
    private final String namaPemesan;
    private final Tiket tiket;
    private final int jumlah;
    private final int total;

    public Pesanan(String namaPemesan, Tiket tiket, int jumlah, int total) {
        this.namaPemesan = namaPemesan;
        this.tiket = tiket;
        this.jumlah = jumlah;
        this.total = total;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public Tiket getTiket() {
        return tiket;
    }

    public int getJumlah() {
        return jumlah;
    }

    public int getTotal() {
        return total;
    }
}
