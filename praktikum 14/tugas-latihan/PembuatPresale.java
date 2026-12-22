public class PembuatPresale extends PembuatTiket {
    @Override
    public Tiket buatTiket() {
        return new TiketPresale();
    }
}
