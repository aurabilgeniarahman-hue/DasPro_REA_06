import java.util.Scanner;;

public class HitungBalokTanpaFungsi_06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;
        System.out.print("Masukkan Panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar: ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah : " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah : " + vol);
        int luasPerm = 2 * (p * l + p * t + l * t);
        System.out.println("Luas permukaan balok adalah : " + luasPerm);
        input.close();
    }
}
