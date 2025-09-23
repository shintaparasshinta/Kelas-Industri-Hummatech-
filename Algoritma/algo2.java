import java.util.Scanner;

public class algo2 {

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; 
        }
        return n * factorial(n - 1); 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan angka yang akan dihitung faktorialnya: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            int result = factorial(number);
            System.out.println("Faktorial dari " + number + " adalah " + result);
        }

        scanner.close();
    }
}