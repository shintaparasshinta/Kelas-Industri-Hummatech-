import java.util.Scanner;

public class tugas_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] lulus = {1001, 1002, 1003, 1004};

        System.out.print("Masukkan NIS : ");
        int nis = input.nextInt();

        boolean apakahLulus = false;

        for (int n : lulus) {
            if (n == nis) {
                apakahLulus = true;
                break;
            }
        }

        System.out.println(apakahLulus);
    }
}
