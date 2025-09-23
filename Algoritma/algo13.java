import java.util.Scanner;

public class algo13 {

    public static int sequentialSearch(String[] array, String key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(key)) { 
                return i; 
            }
        }
        return -1; 
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] data = {"Apple", "Banana", "Cherry", "Date", "Elderberry"};

        System.out.print("Data array: ");
        for (String str : data) {
            System.out.print(str + " ");
        }
        System.out.println();

        System.out.print("Masukkan data yang ingin dicari: ");
        String key = scanner.nextLine();

        int result = sequentialSearch(data, key);

        if (result != -1) {
            System.out.println("Data \"" + key + "\" ditemukan pada indeks ke-" + result);
        } else {
            System.out.println("Data \"" + key + "\" tidak ditemukan dalam array.");
        }

        scanner.close();
    }
}