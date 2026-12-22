public class TiketRegular implements Tiket {
    @Override
    public String getJenis() {
        return "Regular";
    }

    @Override
    public int getHarga() {
        return 75000;
    }
}
