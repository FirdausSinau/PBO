public class PemesananFacade {
    private final DaftarTiket daftarTiket;
    private final DaftarPesanan daftarPesanan;
    private final ValidatorPesanan validator;
    private final LaporanPanitia laporan;

    public PemesananFacade() {
        daftarTiket = new DaftarTiket();
        daftarTiket.tambah(InfoTiketFactory.get("Presale"));
        daftarTiket.tambah(InfoTiketFactory.get("Regular"));
        daftarTiket.tambah(InfoTiketFactory.get("VIP"));

        daftarPesanan = new DaftarPesanan();
        validator = buatRantaiValidasi();
        laporan = new LaporanPanitia(daftarTiket);
    }

    private ValidatorPesanan buatRantaiValidasi() {
        ValidatorJenis jenis = new ValidatorJenis();
        ValidatorJumlah jumlah = new ValidatorJumlah();
        ValidatorKuota kuota = new ValidatorKuota();

        jenis.setNext(jumlah);
        jumlah.setNext(kuota);
        return jenis;
    }

    public void pesan(String namaPemesan, String jenis, int jumlah) {
        if (!validator.validasi(jenis, jumlah)) {
            return;
        }

        Tiket tiket = InfoTiketFactory.get(jenis);
        int total = tiket.getHarga() * jumlah;

        DataTiket.getInstance().catatPenjualan(jenis, jumlah);
        daftarPesanan.tambah(new Pesanan(namaPemesan, tiket, jumlah, total));

        System.out.println("Pesanan berhasil: " + namaPemesan + " - " + jumlah
                + " tiket " + tiket.getJenis() + ", total Rp" + total);
    }

    public DaftarPesanan getDaftarPesanan() {
        return daftarPesanan;
    }

    public LaporanPanitia getLaporan() {
        return laporan;
    }
}
