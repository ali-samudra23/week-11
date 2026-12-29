 class PersegiPanjang {
    double panjang; 
    double lebar;

    public PersegiPanjang(double p, double l) {
        this.panjang = p;
        this.lebar = l;
    }

    public double luas() {
        return panjang * lebar;
    }

    public double keliling() {
        return 2 * (panjang + lebar);
    }

    public boolean persegi() {
        return panjang == lebar;
    }

    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang(9, 1);
        System.out.println("Luas        : " + pp.luas());
        System.out.println("Keliling    : " + pp.keliling());
        System.out.println("Apakah persegi? " + pp.persegi());
    }
}
    

