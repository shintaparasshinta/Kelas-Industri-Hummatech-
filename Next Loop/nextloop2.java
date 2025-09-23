import java.util.Scanner;

public class nextloop2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.print("Masukkan angka kecuali nol (0) agar program terus berjalan : ");
            int usr = input.nextInt();
            if (usr==0) {
                break;
            }
        }input.close();
    }
}
