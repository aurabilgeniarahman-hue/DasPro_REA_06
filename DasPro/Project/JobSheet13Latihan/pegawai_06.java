import java.util.Scanner;

public class pegawai_06 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int jam : jamPegawai) {
            if (jam > max) {
                max = jam;
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        return totalJam > 40 ? "LEMBUR" : "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[][] jam = new int[n][5];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam hari ke-" + (j + 1) + " (0-12): ");
                    int input = sc.nextInt();
                    if (input >= 0 && input <= 12) {
                        jam[i][j] = input;
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }

        System.out.println();
        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jam[i][j];
            }
            System.out.println(nama[i] + " (baris " + i + "): total " + total
                    + ", terbanyak " + cariJamTerbanyak(jam[i])
                    + ", " + tentukanStatusLembur(total) + ".");
        }

        int[] totalHari = new int[5];
        int hariMax = 0;

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < n; i++) {
                totalHari[j] += jam[i][j];
            }
            if (totalHari[j] > totalHari[hariMax]) {
                hariMax = j;
            }
        }

        System.out.print("Total per kolom (hari 1-5): ");
        for (int j = 0; j < 5; j++) {
            System.out.print(totalHari[j] + (j < 4 ? ", " : ""));
        }
        System.out.println(" — hari tertinggi adalah hari " + (hariMax + 1) + ".");

        sc.close();
    }
}
