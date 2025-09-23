import java.io.Console;

public class tugas03 {
public static void main(String[] args) {
    Console input = System.console();

    System.out.print("Jenis kelamin: ");
    String jenisKelamin = input.readLine();

    System.out.print("Masukan nomor sepatu: ");
    int nomorSepatu = Integer.parseInt(input.readLine());

    System.out.print("Apakah sudah menikah: ");
    boolean apakahMenikah = Boolean.parseBoolean(input.readLine());

    System.out.println("==================");
    System.out.println("Jenis Kelamin: " + jenisKelamin);
    System.out.println("Nomor Sepatu: " + nomorSepatu);
    System.err.println("Apakah sudah menikah: " + apakahMenikah);
}    
}
