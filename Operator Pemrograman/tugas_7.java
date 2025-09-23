public class tugas_7 {
    public static void main(String[] args) {
        boolean hasilPerbandingan;
        int a = 10;
        int b = 15;

        System.out.println("Nilai a = " + a + "\nNilai b + " + b + "\n");

        hasilPerbandingan = a == b;
        System.out.println("a == b ? = " + hasilPerbandingan); //false, karena a dan b tidak sama

        hasilPerbandingan = a != b;
        System.out.println("a != b ? = " + hasilPerbandingan); // true, karena a dan b tidak sama

        hasilPerbandingan = a > b;
        System.out.println("a > b ? = " + hasilPerbandingan); // false, karena b lebih besar dari a

        hasilPerbandingan = a < b;
        System.out.println("a < b ? = " + hasilPerbandingan); // true, karena a lebih kecil dari b

        hasilPerbandingan = a >= b;
        System.out.println("a <= b ? = " + hasilPerbandingan); // false, karena b lebih besar sama dengan a

        hasilPerbandingan = a <= b;
        System.out.println("a <= b ? = " + hasilPerbandingan); // true, karena a lebih kecil sama dengan b
    }
}
