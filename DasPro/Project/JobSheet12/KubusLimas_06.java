import java.util.Scanner;

public class KubusLimas_06 {
    // Mengembalikan luas persegi (s * s)
    static int luasPersegi(int s) {
        int luas = s * s;
        return luas;
    }

    // Mengembalikan volume kubus (s^3)
    static int volumeKubus(int s) {
    int vol = s * s * s;
    return vol;
    }

    // Mengembalikan luas permukaan kubus (6 * luas persegi)
    static int luasPermukaanKubus(int s) {
    int luasPerm = 6 * luasPersegi(s);
    return luasPerm;
    }

    // Mengembalikan volume limas persegi bertipe double (luas alas * tinggi / 3.0)
    static double volumeLimasPersegi(int s, int t) {
    double volLimas = (double)(luasPersegi(s) * t) / 3.0;
    return volLimas;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU KUBUS & LIMAS PERSEGI ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s1 = input.nextInt();
                    System.out.println("Luas persegi = " + luasPersegi(s1));
                    break;

                case 2:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s2 = input.nextInt();
                    System.out.println("Volume kubus = " + volumeKubus(s2));
                    break;

                case 3:
                    System.out.print("Masukkan panjang sisi (s): ");
                    int s3 = input.nextInt();
                    System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s3));
                    break;

                case 4:
                    System.out.print("Masukkan panjang sisi alas (s): ");
                    int s4 = input.nextInt();
                    System.out.print("Masukkan tinggi limas (t): ");
                    int t4 = input.nextInt();
                    System.out.println("Volume limas persegi = " + volumeLimasPersegi(s4, t4));
                    break;

                case 0:
                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        } while (pilihan != 0);

        input.close();
    }
}
