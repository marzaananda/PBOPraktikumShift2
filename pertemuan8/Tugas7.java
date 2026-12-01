package pertemuan8;

import java.util.Arrays;
public class Tugas7 {
    public void data(int[] arr, int awal) {
        for (int i = 0; i < arr.length; i++) {
            if (i == 0) {
                arr[i] = awal;
            } else {
                arr[i] = arr[i - 1] * 2;
            }

        }
    }
    public static void main(String[] args) {
        Tugas7 obj = new Tugas7();
        int[] barisData = new int[5];
        obj.data(barisData, 6);
        System.out.println(Arrays.toString(barisData));
    }
}