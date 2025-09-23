import java.util.Scanner;

public class ujian4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah belanjaan anda : ");
        int totalBelanja = input.nextInt();
        int diskon = totalBelanja * 10 / 100;
        int diskon20 = totalBelanja * 20 / 100;
        
        if (totalBelanja >= 500000 && totalBelanja <= 999999) {
            System.out.println("Anda mendapat diskon 10%");
            System.out.println("Sehingga total yang harus dibayarkan Rp. " +  (totalBelanja - diskon));
        } else if (totalBelanja >= 1000000) {
            System.out.println("Anda dapat diskon 20%");
            System.out.println("Sehingga total yang harus dibayarkan Rp. " + (totalBelanja - diskon20));
        } else {
            System.out.println("Anda tidak dapat diskon silahkan tambah belanja " + (totalBelanja - 500000));
        }
        input.close();
    }
}
