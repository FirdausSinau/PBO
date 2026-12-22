public class TiketVip implements Tiket {
    @Override
    public String getJenis() {
        return "VIP";
    }

    @Override
    public int getHarga() {
        return 150000;
    }
}
