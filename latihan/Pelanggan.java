 class Pelanggan {
    String nama;
    static int jumlahObjek = 0; 

    public Pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++; 
    }

    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    public static void main(String[] args) {
        Pelanggan p1 = new Pelanggan("Raisa");
        Pelanggan p2 = new Pelanggan("Bernadya");
        Pelanggan p3 = new Pelanggan("Mesya");

        System.out.println("Total objek Pelanggan dibuat: " + Pelanggan.getJumlahObjek());
    }
}
    

