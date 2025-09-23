import java.util.Scanner;

public class tugas_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Tinggi : ");
        int tinggi = input.nextInt();

        System.out.print("Masukkan Nilai UN : ");
        int nilai = input.nextInt();

        boolean memenuhiSyarat = (tinggi >= 160) && (nilai >= 80);
        
        System.out.println("Apakah memenuhi syarat? : " + memenuhiSyarat);
    }
}
