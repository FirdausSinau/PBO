import java.util.ArrayList;
import java.util.List;

public class DaftarPesanan {
    private final List<Pesanan> daftar = new ArrayList<>();

    public void tambah(Pesanan pesanan) {
        daftar.add(pesanan);
    }

    public Pesanan get(int indeks) {
        return daftar.get(indeks);
    }
}
