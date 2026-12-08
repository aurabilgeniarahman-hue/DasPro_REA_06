import java.util.Scanner;

public class ModifikasiKafe2_06 {
    public static void menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian.");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("=== MENU RESTO KAFE ===");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Capucino - Rp 20.000");
        System.out.println("3. Latte - Rp 22.000");
        System.out.println("4. Teh Tarik - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("7. Mie Goreng - Rp 18.000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang anda inginkan : ");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama pelanggan : ");
        String nama = input.nextLine();
        System.out.print("Apakah member? (y/n) : ");
        String member = input.nextLine();
        boolean isMember = member.equalsIgnoreCase("y");
        System.out.print("Masukkan jam berkunjung : ");
        int jamKunjung = input.nextInt();

        menu(nama, isMember, jamKunjung);

        input.close();
    }
}
