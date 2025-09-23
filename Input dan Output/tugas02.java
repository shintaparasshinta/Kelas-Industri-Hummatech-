import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class tugas02 {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Masukan Nama Sekolah: ");
        String sekolah = input.readLine();

        System.out.print("Masukan Jarak rumah ke Sekolah: ");
        double jarakRumahKeSekolah = Double.parseDouble(input.readLine());

        System.out.print("Masukan kode plat nomor: ");
        char plat = input.readLine().charAt(0);

        System.out.print("Anak ke berapa: ");
        int anakKe = Integer.parseInt(input.readLine());

        System.out.println("======================");
        System.out.println("Nama Sekolah: " + sekolah);
        System.out.println("Jarak Rumah ke Sekolah: " + jarakRumahKeSekolah);
        System.out.println("Kode Plat Nomor: " + plat);
        System.out.println("Anak ke Berapa: " + anakKe);
    }
}
