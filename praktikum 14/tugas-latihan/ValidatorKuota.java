public class ValidatorKuota extends ValidatorPesanan {
    @Override
    public boolean validasi(String jenis, int jumlah) {
        int sisa = DataTiket.getInstance().getSisaKuota(jenis);
        if (jumlah > sisa) {
            System.out.println("Pesanan gagal: sisa kuota " + jenis + " tidak cukup.");
            return false;
        }
        if (next != null) {
            return next.validasi(jenis, jumlah);
        }
        return true;
    }
}
