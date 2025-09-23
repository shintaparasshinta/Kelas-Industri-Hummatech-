public class ujian2 {
    public static void main(String[] args) {
        int nilai1 = 76;
        int nilai2 = 65;
        int nilai3 = 89;
        int nilai4 = 90;
        int nilai5 = 43;

        int total = 0;

        total += nilai1;
        total += nilai2;
        total += nilai3;
        total += nilai4;
        total += nilai5;

        double rataRata = total / 5;

        System.out.println("Total Nilai = " + total);
        System.out.println("Rata-rata Nilai = " + rataRata);
    }
}
