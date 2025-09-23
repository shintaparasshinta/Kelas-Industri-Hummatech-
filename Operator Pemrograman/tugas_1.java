import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan alas segitiga = ");
        int alas = input.nextInt();

        System.out.print("Masukan tinggi alas = ");
        int tinggi = input.nextInt();

        double luas = 0.5 * alas * tinggi;

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~`");
        System.out.println("Luas segitiga adalah = " + luas);

        input.close();
    }
}
