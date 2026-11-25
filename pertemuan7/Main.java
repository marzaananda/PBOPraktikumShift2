package pertemuan7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== TUGAS 1: KELAS & OBJEK ===");
        tugas1.jalankan();

        System.out.println("\n=== TUGAS 2: KELILING PERSEGI PANJANG ===");
        tugas2.jalankan();

        System.out.println("\n=== TUGAS 3: TEBAK BULAN & TANGGAL LAHIR ===");
        tugas3.jalankan();

        System.out.println("\n=== TUGAS 4: SUMPAH PEMUDA (KONSTRUKTOR & METHOD) ===");
        tugas4.jalankan();

        System.out.println("\n=== TUGAS 5: METHOD REKURSIF ===");
        tugas5.jalankan();

        System.out.println("\n=== TUGAS 6: CIVITAS AKADEMIKA FT ===");
        tugas6.jalankan();

        System.out.println("\n=== TUGAS 7: INPUT DATA DENGAN KEYWORD 'THIS' ===");
        tugas7.jalankan(scanner);

        scanner.close();
    }
}