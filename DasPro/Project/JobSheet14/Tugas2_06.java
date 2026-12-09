import java.util.Locale;
import java.util.Scanner;

public class Tugas2_06 {

    // Fungsi rekursif menghitung harga setelah diskon tahap ke-(tahapSaatIni)
    static double hitungDiskonRekursif(double harga, int tahapSaatIni, int totalTahap) {
        if (tahapSaatIni > totalTahap) {
            return harga;
        }

        double hargaBaru = harga * 0.90; // diskon 10% dari harga tahap sebelumnya
        System.out.printf(Locale.forLanguageTag("id-ID"),
                "Harga setelah diskon tahap %d: Rp%.2f%n", tahapSaatIni, hargaBaru);

        return hitungDiskonRekursif(hargaBaru, tahapSaatIni + 1, totalTahap);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = input.nextDouble();

        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = input.nextInt();

        System.out.println();
        double hargaAkhir = hitungDiskonRekursif(hargaAwal, 1, jumlahTahap);

        System.out.printf(Locale.forLanguageTag("id-ID"),
                "%nHarga akhir: Rp%.2f%n", hargaAkhir);

        input.close();
    }
}
