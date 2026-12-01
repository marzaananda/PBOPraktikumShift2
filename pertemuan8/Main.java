package pertemuan8;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // soal 1
        Tugas1 obj = new Tugas1();
        obj.faktorial(5);

        // soal 2
        Tugas2 obj2 = new Tugas2();
        obj2.pangkat(2, 2);
        
        // soal 3
        Tugas3 obj3 = new Tugas3();
        obj3.biner(4);
        
        // soal 4
        Tugas4 objek = new Tugas4(20000);
        Tugas4 objek2 = new Tugas4(20000, 3);
        Tugas4 objek3 = new Tugas4(20000, 3, 10);
        objek.info("info 1");
        objek2.info("info 2");
        objek3.info("info 3");
        
        // soal 5
        Tugas5 obj5 = new Tugas5();
        persegiPanjang bidangLuar = new persegiPanjang(10, 5);
        persegiPanjang bidangDalam = new persegiPanjang(8, 4);

        double luasHitam = obj5.hitungYgHitamNya(bidangLuar, bidangDalam);
        System.out.println("hasil : " + bidangDalam.luas());
        System.out.println("hasil : " + bidangLuar.luas());
        System.out.println("hasil : " + luasHitam);
        
        // soal 6
        Tugas6 obj6 = new Tugas6(10, 10, 101, 10, 111, 100);
        hasilRata hasilAkhir = obj6.hitung();
        System.out.println(hasilAkhir.jmlh);
        System.out.println(hasilAkhir.rata);
        
        // soal 7
        Tugas7 obj7 = new Tugas7();
        int[] barisData = new int[5];
        obj7.data(barisData, 6);
        System.out.println(Arrays.toString(barisData));
    }
}
