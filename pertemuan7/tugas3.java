package pertemuan7;

public class tugas3 {
    public int tebakTanggalLahir(int bulan, int tanggal) {
        // Langkah-langkah trik matematis
        int langkah1 = bulan * 2;
        int langkah2 = langkah1 + 5;
        int langkah3 = langkah2 * 50;
        int langkah4 = langkah3 + tanggal;
        int hasilAkhir = langkah4 - 250;
        
        return hasilAkhir;
    }

    public static void jalankan() {
        tugas3 tebak = new tugas3();
        int bulan = 1;   // Januari
        int tanggal = 14;
        System.out.println("Input: Bulan " + bulan + ", Tanggal " + tanggal);
        System.out.println("Hasil Akhir Tebakan = " + tebak.tebakTanggalLahir(bulan, tanggal));
    }
}
