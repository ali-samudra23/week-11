 class Lingkaran {
    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return 3.14 * jariJari * jariJari;
    }

    public double keliling() {
        return 2 * 3.14 * jariJari;
    }

    public static void main(String[] args) {
        Lingkaran l = new Lingkaran(2);
        System.out.println("Luas     : " + l.luas());
        System.out.println("Keliling : " + l.keliling());
    }
}
    

