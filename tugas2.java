package jobsheet9;

import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlahPesanan = sc.nextInt();
        sc.nextLine();

        String pesanan[] = new String[jumlahPesanan];
        int hargaMenu[] = new int[jumlahPesanan];
        int totalHarga = 0;
        for (int i = 0; i < pesanan.length; i++) {
            System.out.print("Masukkan pesanan ke-" + (i + 1) + ": ");
            pesanan[i] = sc.nextLine();
            System.out.print("Masukkan harga menu ke-" + (i + 1) + ": ");
            hargaMenu[i] = sc.nextInt();
            sc.nextLine();
            totalHarga += hargaMenu[i];
        }
        System.out.println("Total harga: " + totalHarga);
        System.out.println("List menu");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.println(i + 1 + ". " + pesanan[i] + " " + hargaMenu[i]);
        }


    }
}
