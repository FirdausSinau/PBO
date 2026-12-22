import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DaftarTiket implements Iterable<Tiket> {
    private final List<Tiket> daftar = new ArrayList<>();

    public void tambah(Tiket tiket) {
        daftar.add(tiket);
    }

    @Override
    public Iterator<Tiket> iterator() {
        return daftar.iterator();
    }
}
