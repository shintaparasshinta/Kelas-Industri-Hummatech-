import java.util.Scanner;

public class algo3 {

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0; 
        } else if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan jumlah bilangan Fibonacci yang ingin ditampilkan: ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Jumlah deret harus lebih besar dari 0.");
        } else {
            System.out.println("Deret Fibonacci: ");
            for (int i = 0; i < count; i++) {
                System.out.print(fibonacci(i) + " ");
            }
        }

        scanner.close();
    }
}