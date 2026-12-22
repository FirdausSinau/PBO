import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class DataTiket {
    private static DataTiket instance;

    private final Map<String, Integer> sisaKuota = new LinkedHashMap<>();

    private final Map<String, Integer> terjual = new LinkedHashMap<>();

    private DataTiket() {
        isiJenis("Presale", 100);
        isiJenis("Regular", 200);
        isiJenis("VIP", 50);
    }

    public static synchronized DataTiket getInstance() {
        if (instance == null) {
            instance = new DataTiket();
        }
        return instance;
    }

    private void isiJenis(String jenis, int kuota) {
        sisaKuota.put(jenis, kuota);
        terjual.put(jenis, 0);
    }

    public Set<String> getSemuaJenis() {
        return sisaKuota.keySet();
    }

    public int getSisaKuota(String jenis) {
        return sisaKuota.get(jenis);
    }

    public int getTerjual(String jenis) {
        return terjual.get(jenis);
    }

    public void catatPenjualan(String jenis, int jumlah) {
        sisaKuota.put(jenis, sisaKuota.get(jenis) - jumlah);
        terjual.put(jenis, terjual.get(jenis) + jumlah);
    }
}
