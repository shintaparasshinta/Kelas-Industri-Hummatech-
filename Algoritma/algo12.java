import java.util.Scanner;

public class algo12 {
    public static int sequentialSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] data = {34, 7, 23, 32, 5, 62};

        System.out.print("Data array: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Masukkan angka yang ingin dicari: ");
        int key = scanner.nextInt();

        int result = sequentialSearch(data, key);

        if (result != -1) {
            System.out.println("Angka " + key + " ditemukan pada indeks ke-" + result);
        } else {
            System.out.println("Angka " + key + " tidak ditemukan dalam array.");
        }

        scanner.close();
    }
}