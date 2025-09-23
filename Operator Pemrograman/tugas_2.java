import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class tugas_2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukan nilai a = ");
        int a = Integer.parseInt(reader.readLine());

        System.out.print("Masukan nilai b = ");
        int b = Integer.parseInt(reader.readLine());

        System.out.print("Masukan nilai c = ");
        int c = Integer.parseInt(reader.readLine());

        int hasil = a + (b * c);
        
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Hasil dari nilai a + b * c = " + hasil);

    }
}
