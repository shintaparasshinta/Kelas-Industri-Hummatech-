import javax.swing.JOptionPane;

public class ujian3 {
    public static void main(String[] args) {
        int panjang = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Panjang Balok : "));
        int lebar = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Lebar Balok : "));
        int tinggi = Integer.parseInt(JOptionPane.showInputDialog("Masukkan Tinggi Balok : "));
        
        int volume = panjang * lebar * tinggi;

        System.out.println("Volume Balok : " + volume);
    }
}
