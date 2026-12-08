import java.util.Scanner;

public class HitungBalokDenganFungsi_06 {
    static int hitungLuas(int pjg, int lb) {
        int luas = pjg * lb;
        return luas;
    }

    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPerm = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPerm;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol, luasPerm;
        System.out.print("Masukkan panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar: ");
        l = input.nextInt();
        System.out.print("Masukkan Tinggi: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah : " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume balok adalah : " + vol);
        luasPerm = hitungLuasPermukaanBalok(p, l, t);
        System.out.println("Luas permukaan balok adalah : " + luasPerm);

        input.close();
    }
}
