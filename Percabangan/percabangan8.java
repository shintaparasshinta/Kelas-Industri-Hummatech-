package Percabangan;
import java.util.Scanner;

public class percabangan8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka 1 : ");
        int angkaPertama = input.nextInt();

        System.out.print("Masukkan angka 2 : ");
        int angkaKedua = input.nextInt();

        System.out.println("~~~~~~~~~~~~~~~");
        System.out.println("Angka 1 : " + angkaPertama);
        System.out.println("Angka 2 : " + angkaKedua);
        System.out.println("~~~~~~~~~~~~~~~");

        if (angkaPertama % 2 == 0) {
            System.out.println("angka pertama bilangan genap");
            } else if (angkaPertama % 2 != 0) {
                System.out.println("angka pertama bilangan ganjil");
            }
        if (angkaKedua % 2 == 0) {
            System.out.println("angka kedua bilangan genap");
        } else if (angkaKedua % 2 != 0) {
            System.out.println("angka kedua bilangan ganjil");
        }
    }
}
