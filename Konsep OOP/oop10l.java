import javax.swing.JOptionPane;

abstract class Sekolah {
    String nama;

    Sekolah(String nama) {
        this.nama = nama;
    }

    abstract void info();
}

class Guru extends Sekolah {
    int nip;
    String mapel;

    Guru(String nama, int nip, String mapel) {
        super(nama);
        this.nip = nip;
        this.mapel = mapel;
    }

    @Override
    void info() {
        JOptionPane.showMessageDialog(null, "Nama Sekolah: " + nama + "\nNIP: " + nip + "\nMata Pelajaran: " + mapel);
    }
}

class Siswa extends Sekolah {
    int nis;
    int uts;
    int uas;
    int nilaiAkhir;

    Siswa(String nama, int nis, int uts, int uas, int nilaiAkhir) {
        super(nama);
        this.nis = nis;
        this.uts = uts;
        this.uas = uas;
        this.nilaiAkhir = nilaiAkhir;
    }

    @Override
    void info() {
        JOptionPane.showMessageDialog(null, "Nama Sekolah: " + nama + "\nNIS: " + nis + "\nUTS: " + uts + "\nUAS: " + uas + "\nNilai Akhir: " + nilaiAkhir);
    }
}

public class oop10l {
    public static void main(String[] args) {
        String namaSekolah = JOptionPane.showInputDialog("Masukkan nama sekolah:");
        String inputNip = JOptionPane.showInputDialog("Masukkan NIP guru:");
        int nip = Integer.parseInt(inputNip);
        String inputMapel = JOptionPane.showInputDialog("Masukkan mata pelajaran:");
        Guru guru = new Guru(namaSekolah, nip, inputMapel);

        String inputNis = JOptionPane.showInputDialog("Masukkan NIS siswa:");
        int nis = Integer.parseInt(inputNis);
        String inputUts = JOptionPane.showInputDialog("Masukkan nilai UTS:");
        int uts = Integer.parseInt(inputUts);
        String inputUas = JOptionPane.showInputDialog("Masukkan nilai UAS:");
        int uas = Integer.parseInt(inputUas);
        String inputNilaiAkhir = JOptionPane.showInputDialog("Masukkan nilai akhir:");
        int nilaiAkhir = Integer.parseInt(inputNilaiAkhir);
        Siswa siswa = new Siswa(namaSekolah, nis, uts, uas, nilaiAkhir);

        guru.info();
        siswa.info();
    }
}