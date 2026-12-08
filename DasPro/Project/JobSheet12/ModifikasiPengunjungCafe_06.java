public class ModifikasiPengunjungCafe_06 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung : ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        String[] tamu = {"andi", "Budi", "Citra"};
        daftarPengunjung(tamu);
        int totalBelanja = hitungTotalBelanja(15000, 20000, 22000);
        System.out.println("Total belanja: Rp " + totalBelanja);
    }
}
