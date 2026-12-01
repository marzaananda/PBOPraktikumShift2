package pertemuan8;

public class Tugas2 {
    public void pangkat(int a, int b) {
        long hasil = 1;
        for (int i = 0; i < b; i++) {
            hasil *= a;

        }
        System.out.println("hasil : " + hasil);
    }

}
