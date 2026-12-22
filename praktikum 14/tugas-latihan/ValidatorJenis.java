public class ValidatorJenis extends ValidatorPesanan {
    @Override
    public boolean validasi(String jenis, int jumlah) {
        if (!InfoTiketFactory.ada(jenis)) {
            System.out.println("Pesanan gagal: jenis tiket " + jenis + " tidak tersedia.");
            return false;
        }
        if (next != null) {
            return next.validasi(jenis, jumlah);
        }
        return true;
    }
}
