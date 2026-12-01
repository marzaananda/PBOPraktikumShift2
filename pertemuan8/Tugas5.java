package pertemuan8;

class persegiPanjang {
    double panjang, lebar;

    persegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double luas() {
        return panjang * lebar;
    }

}

public class Tugas5 {
    public double hitungYgHitamNya(persegiPanjang luar, persegiPanjang dalam) {
        return luar.luas() - dalam.luas();
    }

    public static void main(String[] args) {

    }

}
