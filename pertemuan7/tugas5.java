package pertemuan7;

public class tugas5 {
    public int hitungFaktorial(int n) {
        if (n <= 1) {
            return 1; // Base case (kondisi berhenti)
        }
        return n * hitungFaktorial(n - 1); // Pemanggilan rekursif
    }

    public static void jalankan() {
        tugas5 rekursif = new tugas5();
        int angka = 5;
        System.out.println("Faktorial dari " + angka + " adalah: " + rekursif.hitungFaktorial(angka));
    }
}
