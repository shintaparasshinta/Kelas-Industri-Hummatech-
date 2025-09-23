import java.util.Scanner;

public class nextloop14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("jumlah : ");
        int a = input.nextInt();
        input.close();

        for (int i = 1; i <= a; i++) {
            for (int j = i; j <= a - 1; j++) {
                System.out.print("  ");
                for (int k = 1; k <= (i * 2) - 1; k++) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
    }
}
