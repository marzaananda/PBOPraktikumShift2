package pertemuan8;

public class Tugas3 {
    public void biner(int angka) {
        if (angka == 0) {
            System.out.println("0");
        }
        StringBuilder biner = new StringBuilder();
        int kode = angka;
        while (kode > 0) {
            biner.insert(0, kode % 2);
            kode /= 2;
        }
        System.out.println("hasil nya : " + biner.toString());
    }

}
