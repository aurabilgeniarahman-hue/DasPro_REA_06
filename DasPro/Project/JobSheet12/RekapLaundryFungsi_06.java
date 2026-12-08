public class RekapLaundryFungsi_06 {
    static final String[] HARI = { "Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu" };

    // Fungsi mengembalikan data berat cucian (kg) sesuai tabel
    static int[][] ambilDataCucian() {
        return new int[][] {
            { 12, 15, 10, 18, 20, 25 }, // Cuci Kering
            { 20, 18, 22, 15, 30, 35 }, // Cuci Setrika
            {  8,  5, 10,  7,  6, 12 }, // Setrika Saja
            {  3,  6,  2,  5,  8, 10 }  // Express
        };
    }

    // Fungsi mengembalikan total berat satu layanan selama 6 hari
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    // Fungsi mengembalikan total berat seluruh layanan selama 6 hari
    static int totalKeseluruhanBerat(int[][] data) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += totalPerLayanan(data, i);
        }
        return total;
    }

    // Fungsi mengembalikan indeks layanan dengan total berat tertinggi
    static int indeksLayananTerbanyak(int[][] data) {
        int idxTerbanyak = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int beratSaatIni = totalPerLayanan(data, i);
            if (beratSaatIni > maxBerat) {
                maxBerat = beratSaatIni;
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    // Fungsi mengembalikan indeks hari dengan total berat cucian terbesar
    static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariSibuk = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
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

    // Fungsi mengembalikan pendapatan untuk satu layanan
    static int hitungPendapatanLayanan(int[][] data, int[] hargaPerKg, int idxLayanan) {
        return totalPerLayanan(data, idxLayanan) * hargaPerKg[idxLayanan];
    }

    // Fungsi mengembalikan total pendapatan seluruh layanan selama 6 hari
    static int hitungTotalPendapatan(int[][] data, int[] hargaPerKg) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            totalPendapatan += hitungPendapatanLayanan(data, hargaPerKg, i);
        }
        return totalPendapatan;
    }

    // Fungsi menampilkan tabel rekap berat cucian
    static void tampilTabel(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        System.out.println("=== TABEL REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-16s %-12s", "Layanan", "Harga/kg");
        for (String hari : HARI) {
            System.out.printf("%-8s", hari);
        }
        System.out.printf("%-8s%n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s Rp%-10d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.printf("%-8d%n", totalPerLayanan(data, i));
        }
    }

    // Fungsi menampilkan ringkasan layanan terbanyak, hari tersibuk, dan pendapatan
    static void tampilRingkasan(int[][] data, String[] namaLayanan, int[] hargaPerKg) {
        int idxTerbanyak = indeksLayananTerbanyak(data);
        int idxSibuk = hariTersibuk(data);

        System.out.println("\n=== RINGKASAN REKAP ===");
        System.out.println("Total berat seluruh cucian : " + totalKeseluruhanBerat(data) + " kg");
        System.out.println("Layanan berat tertinggi    : " + namaLayanan[idxTerbanyak]
                + " (" + totalPerLayanan(data, idxTerbanyak) + " kg)");
        System.out.println("Hari tersibuk              : " + HARI[idxSibuk]
                + " (indeks ke-" + idxSibuk + ")");

        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = hitungPendapatanLayanan(data, hargaPerKg, i);
            System.out.println(namaLayanan[i] + " (" + berat + " kg x Rp" + hargaPerKg[i]
                    + ") = Rp " + pendapatan);
        }
        System.out.println("--------------------------------------------");
        System.out.println("Total pendapatan 6 hari    : Rp " + hitungTotalPendapatan(data, hargaPerKg));
    }

    public static void main(String[] args) {
        String[] namaLayanan = { "Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express" };
        int[] hargaPerKg = { 6000, 8000, 5000, 12000 };
        int[][] dataCucian = ambilDataCucian();

        tampilTabel(dataCucian, namaLayanan, hargaPerKg);
        tampilRingkasan(dataCucian, namaLayanan, hargaPerKg);
    }
}