package jobsheet9;

import java.util.Scanner;

public class tugas3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] menu = { "Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice" };
        Boolean isFound = false;
        System.out.println("Menu: ");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]);
        }

        System.out.print("Input menu yang dicari: ");
        String search = sc.nextLine();
        for (int i = 0; i < menu.length; i++) {
            if (search.equalsIgnoreCase(menu[i])) {
                isFound = true;
                break;
            }
        }

        if (isFound) {
            System.out.println("Menu " + search + " ditemukan");
        } else {
            System.out.println("Menu " + search + " tidak ditemukan");
        }
    }
}
