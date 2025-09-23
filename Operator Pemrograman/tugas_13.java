import java.util.Scanner;

public class tugas_13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Berikut ini manakah yang termasuk jenis operator di dalam pemrograman Java?");
        System.out.println("A. Operator Indosat");
        System.out.println("B. Operator Aritmatika");
        System.out.println("C. Operator Telkomsel");
        System.out.println("D. Operator Assignment");

        System.out.print("Masukkan Pilihan anda : ");
        char pilihan = Character.toUpperCase(input.nextLine().charAt(0)); //dengan "Character.toUpperCase(input.nextLine().charAt(0))", 
                                                                                // jawaban bisa dengan huruf kapital atau tidak.
        if (pilihan == 'B' || pilihan == 'D') {
            System.out.println("Jawaban Anda benar!");
        } else {
            System.out.println("Jawaban Anda salah.");
        }
    }
}
