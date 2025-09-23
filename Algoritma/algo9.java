import java.util.Scanner;

public class algo9{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] arr = {5, 6, 9, 2, 8, 1, 7};

        System.out.print("Masukkan nilai yang ingin dicari (key): ");
        int key = scanner.nextInt();

        int index = sequentialSearch(arr, key);

        if (index != -1) {
            System.out.println("Key " + key + " ditemukan pada indeks ke-" + index);
        } else {
            System.out.println("Key " + key + " tidak ditemukan dalam array.");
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