package pertemuan8;

public class Tugas6 {

    private double[] nilai;

    Tugas6(double... nilai) {
        this.nilai = nilai;

    }

    public hasilRata hitung() {
        double total = 0;
        for (double n : this.nilai) {
            total += n;

        }
        double rataa = (this.nilai.length > 0) ? (total / this.nilai.length) : 0;
        return new hasilRata(rataa, this.nilai.length);
    }

}

class hasilRata {
    double rata;
    int jmlh;

    hasilRata(double rata, int jmlh) {
        this.rata = rata;
        this.jmlh = jmlh;

    }

}
