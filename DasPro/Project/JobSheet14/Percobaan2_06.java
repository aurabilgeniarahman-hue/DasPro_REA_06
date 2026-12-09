import java.util.Scanner;

public class Percobaan2_06 {
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1 = ");
            return 1;
        } else {
            System.out.print(x + "x");
            return x * hitungPangkat(x, y - 1);
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Bilangan yang di hitung: ");
        int x = input.nextInt();
        System.out.print("Pangkat: ");
        int y = input.nextInt();
        System.out.println(hitungPangkat(x, y));
        System.out.println(hitungPangkatIteratif(x, y));

        input.close();
    }
}

