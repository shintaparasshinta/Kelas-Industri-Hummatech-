import java.util.Arrays;
import java.util.Scanner;

public class algo14 {

    public static int binarySearch(int[] array, int key) {
        int low = 0;
        int high = array.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (array[mid] == key) {
                return mid;
            } else if (array[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1; 
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] data = {85, 30, 55, 80, 100, 65, 35, 20, 70, 65, 10, 40, 82, 90};

        System.out.print("Data array sebelum diurutkan: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();

        Arrays.sort(data);

        System.out.print("Data array setelah diurutkan: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Masukkan angka yang ingin dicari: ");
        int key = scanner.nextInt();

        int result = binarySearch(data, key);

        if (result != -1) {
            System.out.println("Angka " + key + " ditemukan pada indeks ke-" + result);
        } else {
            System.out.println("Angka " + key + " tidak ditemukan dalam array.");
        }

        scanner.close();
    }
}