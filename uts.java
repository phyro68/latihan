import java.util.Scanner;

public class uts {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jumlah barang: ");
        int jumlah = input.nextInt();

        String[] namaBarang = new String[jumlah];
        int[] hargaBarang = new int[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("Masukkan nama barang ke-" + (i + 1) + ": ");
            namaBarang[i] = input.next();
            System.out.println("Masukkan harga barang ke-" + (i + 1) + ": ");
            hargaBarang[i] = input.nextInt();
        }

        int totalHarga = 0;
        for (int i = 0; i < jumlah; i++) {
            totalHarga += hargaBarang[i];
        }

        System.out.println("Total harga barang: " + totalHarga);

        if (totalHarga > 100000) {
            System.out.println("Diskon 10%");
            totalHarga -= totalHarga * 0.1;
        } else if (totalHarga > 50000) {
            System.out.println("Diskon 5%");
            totalHarga -= totalHarga * 0.05;
        } else {
            System.out.println("Diskon 0%");
        }

        System.out.println("Grand Total: " + totalHarga);
        input.close();

    }
}
