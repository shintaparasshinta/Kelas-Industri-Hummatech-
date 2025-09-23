import java.util.Scanner;

public class algo10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = {27, 80, 8, 46, 16, 12, 50};

        selectionSort(arr);

        System.out.println("Deret data setelah diurutkan secara ascending:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();

        System.out.print("Masukkan nilai yang ingin dicari (key): ");
        int key = scanner.nextInt();

        int index = sequentialSearch(arr, key);

        if (index != -1) {
            System.out.println("Key " + key + " ditemukan pada indeks ke-" + index);
        } else {
            System.out.println("Key " + key + " tidak ditemukan dalam array.");
        }
    }

    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i; 
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }

            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static int sequentialSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1; 
    }
}