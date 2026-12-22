public class ValidatorJumlah extends ValidatorPesanan {
    @Override
    public boolean validasi(String jenis, int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Pesanan gagal: jumlah tiket harus lebih dari 0.");
            return false;
        }
        if (next != null) {
            return next.validasi(jenis, jumlah);
        }
        return true;
    }
}
