import java.util.Scanner;

public class Percobaan3_06 {
    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return saldo;
        } else {
            return ((1 + (persenLaba / 100)) * hitungLaba(saldo, tahun - 1, persenLaba));
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah saldo awal: ");
        double saldoAwal = input.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        int tahun = input.nextInt();
        System.out.print("Persentase laba per tahun: ");
        double persenLaba = input.nextDouble();
        System.out.println("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, tahun, persenLaba));

        input.close();
    }
}
