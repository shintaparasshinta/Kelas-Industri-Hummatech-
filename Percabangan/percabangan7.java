package Percabangan;
import java.util.Scanner;

public class percabangan7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan Angka 1 :");
        int angka1 = input.nextInt();

        System.out.print("Inputkan Angka 2 :");
        int angka2 = input.nextInt();

        System.out.println("~~~~~~~~~~~~~~~~");
        System.out.println("Angka 1 : " + angka1);
        System.out.println("Angka 2 : "+ angka2);
        System.out.println("~~~~~~~~~~~~~~~");

        if (angka1 > angka2) {
        System.out.println("Angka 1 lebih besar dari Angka 2"); 
        } else if (angka1 < angka2) {
            System.out.println("Angka 2 lebih besar dari Angka 1");
        }else{
            System.out.println("Mohon inputkan angka");
        }
    }
}
