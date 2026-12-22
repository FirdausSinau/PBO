public class Main {
    public static void main(String[] args) {
        PemesananFacade facade = new PemesananFacade();

        facade.pesan("Andi", "Presale", 2);
        facade.pesan("Citra", "Presale", 1);
        facade.pesan("Siti", "Regular", 3);
        facade.pesan("Budi", "VIP", 60);

        DaftarPesanan daftarPesanan = facade.getDaftarPesanan();
        boolean sama = daftarPesanan.get(0).getTiket() == daftarPesanan.get(1).getTiket();
        System.out.println("Objek Tiket Presale dipakai bersama? " + sama);

        LaporanPanitia laporan = facade.getLaporan();
        laporan.cetak();
    }
}
