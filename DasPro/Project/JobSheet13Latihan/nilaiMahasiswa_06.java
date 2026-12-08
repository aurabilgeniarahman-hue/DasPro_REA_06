import java.util.Scanner;

public class nilaiMahasiswa_06 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int lulus = 0;
        int tidakLulus = 0;
        String ulang = "y";

        while (ulang.equalsIgnoreCase("y")) {
            System.out.print("Nama: ");
            String nama = sc.next();

            double kuis;
            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();
            } while (uas < 0 || uas > 100);

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                double tugas;
                do {
                    System.out.print("Nilai Tugas " + i + " (0-100): ");
                    tugas = sc.nextDouble();
                } while (tugas < 0 || tugas > 100);
                totalTugas += tugas;
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            System.out.println(nama + " | NA: " + na + " | " + status);
            System.out.print("Tambah mahasiswa? (y/t): ");
            ulang = sc.next();
        }

        System.out.println("\nJumlah mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah lulus: " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);

        sc.close();
    }
}
