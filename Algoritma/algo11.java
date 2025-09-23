import java.util.Scanner;

public class algo11{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] siswa = {"Misbahul", "Andre", "Ivan", "Andika", "Riyan", "Afrizal"};

        System.out.print("Masukkan nama siswa yang ingin dicari: ");
        String key = scanner.nextLine();

        int index = sequentialSearch(siswa, key);

        if (index != -1) {
            System.out.println("Nama \"" + key + "\" ditemukan pada indeks ke-" + index);
        } else {
            System.out.println("Nama \"" + key + "\" tidak ditemukan dalam daftar.");
        }
    }

    public static int sequentialSearch(String[] arr, String key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equalsIgnoreCase(key)) { 
                return i;
            }
        }
        return -1; 
    }
}