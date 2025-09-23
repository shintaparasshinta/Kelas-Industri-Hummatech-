package Percabangan;
import java.util.Scanner;

public class percabangan6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inputkan kode plat kendaraan : ");
        String kode = input.nextLine();
        char kodePlat = kode.charAt(0);
        System.out.println("Wilayah : ");


        switch (kodePlat) {
            case 'P':
                System.out.println("Jember, Bodowoso, Banyuwangi, Situbondo");
                break;
            case 'B':
                System.out.println("Jakarta");
                break;
            case 'L':
                System.out.println("Kota Surabaya");
            default:
                break;
        }
    }
}
