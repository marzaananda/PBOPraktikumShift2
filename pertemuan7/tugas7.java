package pertemuan7;

import java.util.Scanner;

public class tugas7 {
    private String nama;
    private String npm;
    private String kelas;

    public void setData(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void tampilkanData() {
        System.out.println("\n--- Data Mahasiswa ---");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }

    public static void jalankan(Scanner input) {
        tugas7 dataMhs = new tugas7();

        System.out.print("Masukkan Nama  : ");
        String nama = input.nextLine();
        System.out.print("Masukkan NPM   : ");
        String npm = input.nextLine();
        System.out.print("Masukkan Kelas : ");
        String kelas = input.nextLine();

        dataMhs.setData(nama, npm, kelas);
        dataMhs.tampilkanData();
    }
}
