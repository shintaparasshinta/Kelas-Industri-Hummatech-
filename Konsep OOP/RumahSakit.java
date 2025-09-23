import java.util.ArrayList;
import java.util.Scanner;

class Pasien {
    private String nama;
    private int usia;
    private String penyakit;
    private String alamat;

    public Pasien(String nama, int usia, String penyakit, String alamat) {
        this.nama = nama;
        this.usia = usia;
        this.penyakit = penyakit;
        this.alamat = alamat;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public int getUsia() {
        return usia;
    }

    public String getPenyakit() {
        return penyakit;
    }

    public String getAlamat() {
        return alamat;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public void setPenyakit(String penyakit) {
        this.penyakit = penyakit;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    @Override
    public String toString() {
        return "Nama: " + nama + ", Usia: " + usia + ", Penyakit: " + penyakit + ", Alamat: " + alamat;
    }
}

public class RumahSakit {
    private static ArrayList<Pasien> daftarPasien = new ArrayList<>();

    public static void tambahPasien(Pasien pasien) {
        daftarPasien.add(pasien);
        System.out.println("Pasien berhasil ditambahkan.");
    }

    public static void tampilkanPasien() {
        if (daftarPasien.isEmpty()) {
            System.out.println("Belum ada data pasien.");
        } else {
            System.out.println("\nDaftar Pasien:");
            for (int i = 0; i < daftarPasien.size(); i++) {
                System.out.println((i + 1) + ". " + daftarPasien.get(i));
            }
        }
    }

    public static void ubahDataPasien(int index, Pasien pasienBaru) {
        if (index >= 0 && index < daftarPasien.size()) {
            daftarPasien.set(index, pasienBaru);
            System.out.println("Data pasien berhasil diubah.");
        } else {
            System.out.println("Index pasien tidak valid.");
        }
    }

    public static void hapusPasien(int index) {
        if (index >= 0 && index < daftarPasien.size()) {
            daftarPasien.remove(index);
            System.out.println("Pasien berhasil dihapus.");
        } else {
            System.out.println("Index pasien tidak valid.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean selesai = false;

        while (!selesai) {
            System.out.println("\nMenu Rumah Sakit:");
            System.out.println("1. Tambah Pasien");
            System.out.println("2. Tampilkan Pasien");
            System.out.println("3. Ubah Data Pasien");
            System.out.println("4. Hapus Pasien");
            System.out.println("5. Keluar");
            System.out.print("Pilihan: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Membaca newline setelah input integer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Masukkan usia: ");
                    int usia = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Masukkan penyakit: ");
                    String penyakit = scanner.nextLine();
                    System.out.print("Masukkan alamat: ");
                    String alamat = scanner.nextLine();
                    Pasien pasienBaru = new Pasien(nama, usia, penyakit, alamat);
                    tambahPasien(pasienBaru);
                    break;

                case 2:
                    tampilkanPasien();
                    break;

                case 3:
                    tampilkanPasien();
                    System.out.print("Masukkan nomor pasien yang ingin diubah: ");
                    int indexUbah = scanner.nextInt() - 1;
                    scanner.nextLine();
                    System.out.print("Masukkan nama baru: ");
                    String namaBaru = scanner.nextLine();
                    System.out.print("Masukkan usia baru: ");
                    int usiaBaru = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Masukkan penyakit baru: ");
                    String penyakitBaru = scanner.nextLine();
                    System.out.print("Masukkan alamat baru: ");
                    String alamatBaru = scanner.nextLine();
                    Pasien pasienUbah = new Pasien(namaBaru, usiaBaru, penyakitBaru, alamatBaru);
                    ubahDataPasien(indexUbah, pasienUbah);
                    break;

                case 4:
                    tampilkanPasien();
                    System.out.print("Masukkan nomor pasien yang ingin dihapus: ");
                    int indexHapus = scanner.nextInt() - 1;
                    hapusPasien(indexHapus);
                    break;

                case 5:
                    selesai = true;
                    System.out.println("Terima kasih telah menggunakan sistem.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

        scanner.close();
    }
}
