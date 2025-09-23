import javax.swing.JOptionPane;

public class tugas_5 {
    public static void main(String[] args) {
        
        int sirup = 5;
        int detergen = 6;
        int mieInstan = 10;

        int tambahSirup = Integer.parseInt(JOptionPane.showInputDialog("Masukkan jumlah tambah sirup : "));
        int tambahDetergen = Integer.parseInt(JOptionPane.showInputDialog("Masukkan jumlah tambah detergen : "));
        int tambahMieInstan = Integer.parseInt(JOptionPane.showInputDialog("Masukkan jumlah tambah mie instan : "));

        sirup += tambahSirup;
        detergen += tambahDetergen;
        mieInstan += tambahMieInstan;

        JOptionPane.showMessageDialog(null,"Jumlah Sirup : " + sirup + "botol");
        JOptionPane.showMessageDialog(null,"Jumlah Detergen : " + detergen + "bungkus");
        JOptionPane.showMessageDialog(null,"Jumlah Mie Instan : " + mieInstan + "bungkus");
    }
}
