public class tugas_6 {
    public static void main(String[] args) {
        int a = 10;
        int b = 8;
        int c = 6;
        int d = 15;

        System.out.println("Nilai a = " + a++); // Karena a menggunakan post-increment (a++), maka program mencetak 10.
        System.out.println("Nilai b = " + ++b); // Karena b menggunakan pre-increment (++b), maka nilai b langsung bertambah 1 menjadi 9.
        System.out.println("Nilai c = " + c--); // Karena c menggunakan post-decrement (c--), maka program mencetak 6.
        System.out.println("Nilai d = " + --d); // Karena d menggunakan pre-decrement (--d), maka nilai d langsung berkurang 1 menjadi 14.
    }
}
