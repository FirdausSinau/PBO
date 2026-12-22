public class PembuatVip extends PembuatTiket {
    @Override
    public Tiket buatTiket() {
        return new TiketVip();
    }
}
