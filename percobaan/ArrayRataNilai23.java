package jobsheet9.percobaan;

import java.util.Scanner;

public class ArrayRataNilai23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nilaiMhs[] = new int[4];
        double total = 0, rata2, CountLulus = 0, countTidakLulus = 0, rata2Lulus, rata2TidakLulus;
        int lulus = 0;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = sc.nextInt();
            total += nilaiMhs[i];
            if (nilaiMhs[i] > 70) {
                lulus += 1;
                CountLulus += nilaiMhs[i];
            } else {
                countTidakLulus += nilaiMhs[i];
            }
        }

        rata2Lulus = CountLulus / lulus;
        rata2TidakLulus = countTidakLulus / (nilaiMhs.length - lulus);
        rata2 = total / nilaiMhs.length;
        System.out.println("Jumlah mahasiswa lulus = " + lulus);
        System.out.println("Rata-rata nilai lulus = " + rata2Lulus );
        System.out.println("Rata-rata nilai tidak lulus = " + rata2TidakLulus );
    }
}
