package Percabangan;
import java.util.Scanner;

public class percabangan9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Pilihan menu : ");
        System.out.println("1. Penentuan Angka Terbesar ");
        System.out.println("2. Penetuan Angka Ganjil dan Genap");
        System.out.print("Masukkan pilihan anda : ");
        int pilihan = input.nextInt();
        System.out.println("Program yang anda pilih : " + pilihan);
        System.out.println("~~~~~~~~~~~~~~~");
        

        switch (pilihan) {
            case 1:
            System.out.print("Masukkan angka 1 : ");
            int angka1 = input.nextInt();
            System.out.print("Masukkan angka 2 : ");
            int angka2 = input.nextInt();
            System.out.println("================");
            System.out.println("Angka 1 : " + angka1);
            System.out.println("Angka 2 : " + angka2);
            System.out.println("================");
            
            if (angka1 > angka2) {
                System.out.println("angka 1 lebih besar dari angka 2"); 
            } else if (angka1 < angka2) {
                System.out.println("angka 2 lebih besar dari angka 1");
            }
            break;
            case 2:
            System.out.print("Masukkan angka 1 : ");
            int angkaPertama = input.nextInt();
            System.out.print("Masukkan angka 2 : ");
            int angkaKedua = input.nextInt();
            System.out.println("================");
            System.out.println("Angka 1 : " + angkaPertama);
            System.out.println("Angka 2 : " + angkaKedua);
            System.out.println("================");
            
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
            break;
            default:
            System.out.println("inputan anda salah");
                break;
        } 
    }
}
