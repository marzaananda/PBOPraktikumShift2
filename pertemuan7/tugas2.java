package pertemuan7;

public class tugas2 {
    public double hitungKeliling(double panjang, double lebar) {
        return 2 * (panjang + lebar);
    }

    public static void jalankan() {
        tugas2 pp = new tugas2();
        double p = 12.0;
        double l = 5.0;
        System.out.println("Panjang = " + p + ", Lebar = " + l);
        System.out.println("Keliling Persegi Panjang = " + pp.hitungKeliling(p, l));
    }
}
