public class LaporanPanitia {
    private final DaftarTiket daftarTiket;

    public LaporanPanitia(DaftarTiket daftarTiket) {
        this.daftarTiket = daftarTiket;
    }

    public void cetak() {
        DataTiket data = DataTiket.getInstance();

        System.out.println("=== Laporan Panitia - Festival Musik Kampus ===");
        System.out.printf("%-10s | %-8s | %-12s%n", "Jenis", "Terjual", "Sisa Kuota");
        for (Tiket tiket : daftarTiket) {
            String jenis = tiket.getJenis();
            System.out.printf("%-10s | %-8d | %-12d%n",
                    jenis, data.getTerjual(jenis), data.getSisaKuota(jenis));
        }
    }
}
