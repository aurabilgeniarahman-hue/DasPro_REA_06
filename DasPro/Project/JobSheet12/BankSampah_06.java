import java.util.Scanner;

public class BankSampah_06 {
    static final double HARGA_PER_KG = 3000.0;

    // Membaca berat setoran N nasabah dan mengembalikan array double[]
    static double[] inputSetoran(Scanner input, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    // Menampilkan berat setoran setiap nasabah
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN SAMPAH ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }

    // Menghitung dan mengembalikan total berat setoran seluruh nasabah
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    // Menghitung dan mengembalikan saldo (Rp) dari berat setoran dan harga per kg
    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    // Mengembalikan indeks nasabah dengan setoran terbesar
    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbesar]) {
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }

    // Fungsi utama untuk membaca N, memanggil seluruh fungsi, dan menampilkan hasil
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            input.close();
            return;
        }

        double[] dataSetoran = inputSetoran(input, n);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah : " + totalBerat + " kg");
        System.out.println("Total saldo keseluruhan (Rp3.000/kg) : Rp " + hitungSaldo(totalBerat, HARGA_PER_KG));

        System.out.println("\n=== SALDO SETIAP NASABAH ===");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldoNasabah = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.println("Nasabah ke-" + (i + 1) + " : Rp " + saldoNasabah);
        }

        int idxTerbanyak = nasabahTerbanyak(dataSetoran);
        System.out.println("\n=== NASABAH SETORAN TERBANYAK ===");
        System.out.println("Nasabah ke-" + (idxTerbanyak + 1) + " (indeks ke-" + idxTerbanyak + ") dengan setoran " + dataSetoran[idxTerbanyak] + " kg");

        input.close();
    }
}
