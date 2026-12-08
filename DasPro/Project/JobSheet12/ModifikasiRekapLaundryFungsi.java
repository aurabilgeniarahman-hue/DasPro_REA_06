import java.util.Scanner;

public class ModifikasiRekapLaundryFungsi {
    static long totalPerLayanan(int[][] data, int idxLayanan) {
        long total = 0;
        for (int berat : data[idxLayanan]) {
            total += berat;
        }
        return total;
    }

    static long totalKeseluruhanBerat(int[][] data) {
        long total = 0;
        for (int i = 0; i < data.length; i++) {
            total += totalPerLayanan(data, i);
        }
        return total;
    }

    static int indeksLayananTerbanyak(int[][] data) {
        int idxTerbanyak = 0;
        long maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            long beratSaatIni = totalPerLayanan(data, i);
            if (beratSaatIni > maxBerat) {
                maxBerat = beratSaatIni;
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    static int hariTersibuk(int[][] data) {
        int idxHariSibuk = 0;
        long maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < data[0].length; j++) {
            long totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariSibuk = j;
            }
        }
        return idxHariSibuk;
    }

    static long hitungPendapatanLayanan(int[][] data, long[] hargaPerKg, int idxLayanan) {
        return totalPerLayanan(data, idxLayanan) * hargaPerKg[idxLayanan];
    }

    static long hitungTotalPendapatan(int[][] data, long[] hargaPerKg) {
        long totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            totalPendapatan += hitungPendapatanLayanan(data, hargaPerKg, i);
        }
        return totalPendapatan;
    }

    static void tampilTabel(int[][] data, String[] namaLayanan, long[] hargaPerKg) {
        System.out.println("\n=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-20s %-14s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }
        System.out.printf("%-12s%n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-20s Rp%-12d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
            }
            System.out.printf("%-12d%n", totalPerLayanan(data, i));
        }
    }

    static void tampilRingkasan(int[][] data, String[] namaLayanan, long[] hargaPerKg) {
        int idxTerbanyak = indeksLayananTerbanyak(data);
        int idxSibuk = hariTersibuk(data);

        System.out.println("\n=== RINGKASAN REKAP ===");
        System.out.println("Total berat seluruh cucian : " + totalKeseluruhanBerat(data) + " kg");
        System.out.println("Layanan berat tertinggi    : " + namaLayanan[idxTerbanyak]
                + " (" + totalPerLayanan(data, idxTerbanyak) + " kg)");
        System.out.println("Hari tersibuk              : Hari ke-" + (idxSibuk + 1));

        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            long berat = totalPerLayanan(data, i);
            long pendapatan = hitungPendapatanLayanan(data, hargaPerKg, i);
            System.out.println(namaLayanan[i] + " (" + berat + " kg x Rp" + hargaPerKg[i]
                    + ") = Rp " + pendapatan);
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total pendapatan " + data[0].length + " hari       : Rp "
                + hitungTotalPendapatan(data, hargaPerKg));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();
        input.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            input.close();
            return;
        }

        String[] namaLayanan = new String[jumlahLayanan];
        long[] hargaPerKg = new long[jumlahLayanan];
        int[][] dataCucian = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = input.nextLine();
            System.out.print("Masukkan harga per kg untuk " + namaLayanan[i] + ": Rp");
            hargaPerKg[i] = input.nextLong();
            input.nextLine();

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Masukkan berat cucian " + namaLayanan[i]
                        + " pada Hari ke-" + (j + 1) + " (kg): ");
                dataCucian[i][j] = input.nextInt();
            }
            input.nextLine();
        }

        tampilTabel(dataCucian, namaLayanan, hargaPerKg);
        tampilRingkasan(dataCucian, namaLayanan, hargaPerKg);
        input.close();
    }
}
