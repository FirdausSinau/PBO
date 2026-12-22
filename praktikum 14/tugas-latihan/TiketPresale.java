public class TiketPresale implements Tiket {
    @Override
    public String getJenis() {
        return "Presale";
    }

    @Override
    public int getHarga() {
        return 50000;
    }
}
