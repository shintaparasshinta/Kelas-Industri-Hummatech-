import javax.swing.JOptionPane;

public class ujian1 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("Masukkan Nama Lengkap : ");
        int nomorAbsen = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Nomor Absen : "));
        int umur = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Umur : "));
        String alamat = JOptionPane.showInputDialog("Masukkan Alamat : ");
        String sekolah = JOptionPane.showInputDialog("Masukkan Sekolah : ");
        Long noTelp = Long.parseLong(JOptionPane.showInputDialog("Masukkan Nomor Telepon : "));
        Double tinggiBadan = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Tinggi Badan : "));
        Double beratBadan = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Berat Badan"));
        String kota = JOptionPane.showInputDialog("Masukkan Kota : ");

        System.out.println("Nama Lengkap : " + nama);
        System.out.println("Nomor Absen : " +nomorAbsen);
        System.out.println("Umur : " + umur);
        System.out.println("Alamat : " + alamat);
        System.out.println("Sekolah : " + sekolah);
        System.out.println("No Telepon : " + noTelp);
        System.out.println("Tinggi Badan : " + tinggiBadan);
        System.out.println("Berat Badan : " +beratBadan);
        System.out.println("Kota : " + kota);
    }
}
