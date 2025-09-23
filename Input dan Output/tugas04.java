import javax.swing.JOptionPane;

public class tugas04 {
    public static void main(String[] args) {
        String namaLengkap = JOptionPane.showInputDialog("Masukan Nama Lengkap anda: ");
        int nis = Integer.parseInt(JOptionPane.showInputDialog("Masukan NISN anda: "));
        int umur = Integer.parseInt(JOptionPane.showInputDialog("Masukan Umur anda: "));

        System.out.println("Nama Lengkap anda adalah: " + namaLengkap);
        System.out.println("NIS anda adalah: " + nis);
        System.out.println("Umur anda adalah: " + umur);
    }
}
