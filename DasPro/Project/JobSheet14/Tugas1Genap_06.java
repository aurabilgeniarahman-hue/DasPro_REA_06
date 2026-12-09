import java.util.Scanner;

public class Tugas1Genap_06 {

    // Fungsi rekursif untuk menghitung jumlah N bilangan genap pertama
    static int jumlahGenapRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        return (2 * n) + jumlahGenapRekursif(n - 1);
    }

    // Mencetak deret bilangan genap ke-1 sampai ke-n secara berurutan
    static void cetakDeretRekursif(int current, int n) {
        if (current > n) {
            return;
        }
        System.out.print(2 * current);
        if (current < n) {
            System.out.print(" + ");
        }
        cetakDeretRekursif(current + 1, n);
    }

    // Fungsi iteratif untuk menghitung dan mencetak deret N bilangan genap pertama
    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int genap = 2 * i;
            total += genap;
            System.out.print(genap);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = input.nextInt();

        System.out.println("\nRekursif:");
        if (n > 0) {
            cetakDeretRekursif(1, n);
            System.out.println(" = " + jumlahGenapRekursif(n));
        } else {
            System.out.println("0 = 0");
        }

        System.out.println("\nIteratif:");
        if (n > 0) {
            int hasilIteratif = jumlahGenapIteratif(n);
            System.out.println(" = " + hasilIteratif);
        } else {
            System.out.println("0 = 0");
        }

        input.close();
    }
}
