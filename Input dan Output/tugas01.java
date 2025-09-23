import java.util.Scanner;
public class tugas01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan nama anda: ");
        String namaLengkap = input.nextLine();

        System.out.print("Masukan usia anda: ");
        int usia = input.nextInt();

        System.out.print("Masukan kota asal anda: ");
        String kotaAsal = input.nextLine();

        input.nextLine();

        System.out.print("Masukan tinggi badan anda: ");
        double tinggiBadan = input.nextDouble();

        System.out.println("========= BIODATA =========");
        System.out.println("Nama anda adalah : " + namaLengkap);
        System.out.println("Usia anda adalah : " + usia);
        System.out.println("Kota Asal anda adalah : " + kotaAsal);
        System.out.println("Tinggi badan anda adalah : " + tinggiBadan);
    }
}
