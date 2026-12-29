 class Kendaraan {
    String merk;
    int tahunProduksi;

    public Kendaraan(String merk, int tahunProduksi) {
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
    }

    public int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    @Override
    public String toString() {
        return "Kendaraan [Merk: " + merk + ", Tahun: " + tahunProduksi + "]";
    }

    public static void main(String[] args) {
        Kendaraan k = new Kendaraan("Alphard", 1937);
        System.out.println(k.toString());
        System.out.println("Umur kendaraan: " + k.umur(2026) + " tahun");
    }
}