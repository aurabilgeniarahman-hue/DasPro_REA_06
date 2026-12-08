import java.util.Scanner;

public class Kafe3_06 {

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
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang anda inginkan");
    }

    public static int hitungTotalHarga(int pilihanMenu, int banyakItem) {
        int hargaItem[] = { 15000, 20000, 22000, 12000, 10000, 18000 };
        
        int hargaTotal = hargaItem[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        menu("Andi", true);

        System.out.print("Masukkan nomor item yang dipilih : ");
        int pilihanMenu = input.nextInt();
        System.out.print("Masukkan jumlah item yang ingin di pesan : ");
        int banyakItem = input.nextInt();

        int totalbayar = hitungTotalHarga(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan anda adalah : Rp " + totalbayar);

        input.close();
    }
}
