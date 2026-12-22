import java.util.LinkedHashMap;
import java.util.Map;

public class InfoTiketFactory {
    private static final Map<String, Tiket> cache = new LinkedHashMap<>();

    private static final Map<String, PembuatTiket> daftarPembuat = new LinkedHashMap<>();

    static {
        daftarPembuat.put("Presale", new PembuatPresale());
        daftarPembuat.put("Regular", new PembuatRegular());
        daftarPembuat.put("VIP", new PembuatVip());
    }

    private InfoTiketFactory() {
    }

    public static boolean ada(String jenis) {
        return daftarPembuat.containsKey(jenis);
    }

    public static Tiket get(String jenis) {
        Tiket tiket = cache.get(jenis);
        if (tiket == null) {
            PembuatTiket pembuat = daftarPembuat.get(jenis);
            if (pembuat == null) {
                return null;
            }
            tiket = pembuat.buatTiket();
            cache.put(jenis, tiket);
        }
        return tiket;
    }
}
