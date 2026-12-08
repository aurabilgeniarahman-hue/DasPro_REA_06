import java.util.Scanner;

public class BioskopWithScanner_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int baris, kolom;
        String nama, pilihan;
        String penonton[][] = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama : ");
            nama = input.nextLine();
            System.out.print("Masukkan baris : ");
            baris = input.nextInt();
            System.out.print("Masukkan kolom : ");
            kolom = input.nextInt();
            input.nextLine(); 

            penonton[baris - 1][kolom - 1] = nama;
            
            System.out.print("Input penonton lainnya? (y/n) : ");
            pilihan = input.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
        input.close();
    }
}
