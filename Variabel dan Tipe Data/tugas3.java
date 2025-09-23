public class tugas3 {
    public static void main(String[] args) {
        int var = 10;
        var = 20;
        System.out.println("Nilai var : " + var);

        int konst = 10;
        konst = 20;

        // terdapat error dibagian "konst",
        //  karena dibagian "konst" sudah dideklarasikan menjadi final,
        //  yang dimana variabel final bersifat konstan (tetap),
        // sehingga hanya bisa diinisialisasi satu kali.
    }
}