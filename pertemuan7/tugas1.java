package pertemuan7;


public class tugas1 {
    String merek;
    String tipe;

    public tugas1(String merek, String tipe) {
        this.merek = merek;
        this.tipe = tipe;
    }

    public void tampilkanInfo() {
        System.out.println("Contoh Objek Laptop: " + merek + " " + tipe);
    }

    public static void jalankan() {
        tugas1 laptopSaya = new tugas1("Lenovo", "ThinkPad X1");
        laptopSaya.tampilkanInfo();
    }
}
