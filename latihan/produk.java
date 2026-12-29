public class produk {
    String nama;
    int stok;

    public produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah > 0 && jumlah <= stok) {
            stok -= jumlah;
            System.out.println("Stok " + nama + " berkurang " + jumlah + ". Sisa: " + stok);
        } else {
            System.out.println("Pengurangan gagal! Stok tidak mencukupi atau jumlah tidak valid.");
        }
    }

    public static void main(String[] args) {
        produk[] daftarProduk = new produk[2];
        daftarProduk[0] = new produk("Gitar", 123);
        daftarProduk[1] = new produk("Suling", 25);

        daftarProduk[0].kurangiStok(4);
        daftarProduk[1].kurangiStok(12); 
    }
}