import java.util.Scanner;

public class ModifikasiBioskopWithScanner_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[][] penonton = new String[4][2];
        int menu;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                System.out.print("Masukkan nama: ");
                String nama = input.nextLine();

                while (true) {
                    System.out.print("Masukkan baris (1-4): ");
                    int baris = input.nextInt();
                    System.out.print("Masukkan kolom (1-2): ");
                    int kolom = input.nextInt();

                    if (baris < 1 || baris > penonton.length
                            || kolom < 1 || kolom > penonton[baris - 1].length) {
                        System.out.println("Nomor baris atau kolom tidak tersedia. Silakan coba lagi.");
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi penonton lain. Silakan pilih kursi lain.");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        input.nextLine();
                        System.out.println("Data berhasil disimpan.");
                        break;
                    }
                }

            } else if (menu == 2) {
                System.out.println("\n--- Daftar Penonton ---");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        String namaPenonton = penonton[i][j] == null ? "***" : penonton[i][j];
                        System.out.print(namaPenonton + "\t");
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Keluar dari program.");
            } else {
                System.out.println("Menu tidak valid.");
            }
        } while (menu != 3);

        input.close();
    }
}
