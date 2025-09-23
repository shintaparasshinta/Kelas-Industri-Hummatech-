import java.util.Scanner;

public class nextloop9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukkan jumlah bintang : ");
        int user = input.nextInt();
        input.close();
        
        for (int i = 1; i <= user; i++) {
            for (int j = 1; j <= user; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
