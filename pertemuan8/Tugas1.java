package pertemuan8;

public class Tugas1 {
    public void faktorial(int a){
        long hasil = 1;
        for (int i = 2; i <= a; i++) {
            hasil *= i;
        }
        System.out.println("hasilnya : " + hasil);
    }

}
