import java.util.Scanner;

public class ModifikasiKafe3_06 {
    public static void menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian.");
        }

        System.out.println("=== MENU RESTO KAFE ===");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Capucino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Ayam - Rp 18.000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang anda inginkan (masukkan 0 untuk selesai)");
    }

    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int hargaItem[] = { 15000, 20000, 22000, 12000, 10000, 18000 };

        int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persentaseDiskon = 0;

        if ("DISKON50".equals(kodePromo)) {
            persentaseDiskon = 50;
        } else if ("DISKON30".equals(kodePromo)) {
            persentaseDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persentaseDiskon += 10;
        }

        return total * persentaseDiskon / 100;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Apakah pelanggan member? (y/n) : ");
        boolean isMember = input.nextLine().equalsIgnoreCase("y");
        menu("Andi", isMember);

        int totalBayar = 0;
        int pilihanMenu;
        do {
            System.out.print("Masukkan nomor item yang dipilih (0 untuk selesai) : ");
            pilihanMenu = input.nextInt();

            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin di pesan : ");
            int banyakItem = input.nextInt();

            totalBayar += hitungTotalHarga(pilihanMenu, banyakItem);
        } while (true);

        input.nextLine();
        System.out.print("Masukkan kode promo : ");
        String kodePromo = input.nextLine();

        int diskon = hitungDiskon(totalBayar, kodePromo, isMember);
        System.out.println("Total harga pesanan : Rp " + totalBayar);
        System.out.println("Besar diskon : Rp " + diskon);
        System.out.println("Total yang harus dibayar : Rp " + (totalBayar - diskon));
        input.close();
    }
}