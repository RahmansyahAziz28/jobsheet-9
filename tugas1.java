package jobsheet9;

import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int jumlahMahasiswa = 0, avg = 0, highest = 0, lowest = 0;
        double finalAverage;
        int nilai[];
        
        System.out.print("Masukkan jumlah mahasiswa: ");
        jumlahMahasiswa = sc.nextInt();
        nilai = new int[jumlahMahasiswa];
        
        for (int i = 0; i < jumlahMahasiswa; i++){
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
            avg += nilai[i];

            if (i == 0) {
                highest = nilai[i];
                lowest = nilai[i];
            } else {
                if (nilai[i] > highest) {
                    highest = nilai[i];
                } else if (nilai[i] < lowest) {
                    lowest = nilai[i];
                }
            }
        }

        finalAverage = avg / jumlahMahasiswa;

        for (int i = 0; i < jumlahMahasiswa; i++){
            System.out.println("Nilai Mahasiswa ke-" + (i + 1) + " adalah " + nilai[i]);
        }

        System.out.println("Nilai tertinggi adalah: " + highest);
        System.out.println("Nilai terendah adalah: " + lowest);
        System.out.println("Rata-rata nilai adalah: " + finalAverage);
    }
}
