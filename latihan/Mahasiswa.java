 class Mahasiswa {
    private String nama;
    private double ipk;

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    public void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4) {
            this.ipk = ipk;
        } else {
            System.out.println("Error: IPK harus berada di antara 0 sampai 4!");
        }
    }

    public double getIpk() {
        return ipk;
    }

    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa("Andra and the Backbone");
        mhs.setIpk(4.5); 
        mhs.setIpk(3.75); 
        System.out.println("IPK " + mhs.nama + ": " + mhs.getIpk());
    }
}