package pertemuan8;

public class Tugas4 {
    private double harga;
    private int jmlh;
    private double diskon;

    Tugas4(double harga) {
        this(harga,1,0);
    }

    Tugas4(double harga, int jmlh) {
        this.harga = harga;
        this.jmlh = jmlh;
    }

    Tugas4(double harga, int jmlh, double diskon) {
        this.harga = harga;
        this.jmlh = jmlh;
        this.diskon = diskon;
    }

    public double hitung() {
        double subTotal = harga * jmlh;
        double potongan = subTotal * (diskon / 100.0);
        return subTotal - potongan;
    }

    public void info(String label) {
        System.out.println(label + " -> Harga: " + harga + ", Jumlah: " + jmlh
                + ", Diskon: " + diskon + "% | Total: " + hitung());
    }
    public static void main(String[] args) {
        Tugas4 obj = new Tugas4(20000);
        Tugas4 obj2 = new Tugas4(20000,3);
        Tugas4 obj3 = new Tugas4(20000,3,10);
        obj.info("info 1");
        obj2.info("info 2");
        obj3.info("info 3");
    }
}
