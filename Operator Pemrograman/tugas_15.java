import java.util.Scanner;

public class tugas_15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nilai a: ");
        int a = input.nextInt();

        System.out.print("Masukkan nilai b: ");
        int b = input.nextInt();

        int hasil;
        hasil = a & b;
        System.out.println("hasil dari a & b : " + hasil);
        hasil = a | b;
        System.out.println("hasil dari a | b : " + hasil);
        hasil = a ^ b;
        System.out.println("hasil dari a ^ b : " + hasil);
        hasil = ~a;
        System.out.println("hasil dari ~a : " + hasil);
        hasil = a << 2;
        System.out.println("hasil dari a << 2 : " + hasil);
        hasil = b >> 2;
        System.out.println("hasil dari b >> 2 : " + hasil);

    }
}
