public class PembuatRegular extends PembuatTiket {
    @Override
    public Tiket buatTiket() {
        return new TiketRegular();
    }
}
