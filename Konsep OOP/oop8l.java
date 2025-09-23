import java.util.Scanner;

class RumahSakit {
    String namaRS;

    RumahSakit(String namaRS) {
        this.namaRS = namaRS;
    }

    void setNamaRS(String namaRS) {
        this.namaRS = namaRS;
    }
}

class Pasien {
    String nama;
    String penyakit;
    String noKamar;
    int ktp;

    Pasien(String nama, String penyakit, String noKamar, int ktp) {
        this.nama = nama;
        this.penyakit = penyakit;
        this.noKamar = noKamar;
        this.ktp = ktp;
    }

    void setData(String nama, String penyakit, String noKamar, int ktp) {
        this.nama = nama;
        this.penyakit = penyakit;
        this.noKamar = noKamar;
        this.ktp = ktp;
    }

    void tampil() {
        System.out.println("Nama Pasien: " + nama);
        System.out.println("Penyakit: " + penyakit);
        System.out.println("Nomer Kamar: " + noKamar);
        System.out.println("Nomer KTP: " + ktp);
    }
}

class Dokter {
    String nama;
    String spesialis;

    Dokter(String nama, String spesialis) {
        this.nama = nama;
        this.spesialis = spesialis;
    }

    void setData(String nama, String spesialis) {
        this.nama = nama;
        this.spesialis = spesialis;
    }

    void tampil() {
        System.out.println("Nama Dokter: " + nama);
        System.out.println("Spesialis: " + spesialis);
    }
}

public class oop8l {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        RumahSakit rs = new RumahSakit("RSIA Malang"); 
        Pasien[] pasien = new Pasien[100];
        Dokter[] dokter = new Dokter[100]; 
        int pasienCount = 0;
        int dokterCount = 0;
        int pilihan;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Input");
            System.out.println("2. Update");
            System.out.println("3. View");
            System.out.println("4. Exit");
            System.out.print("Pilih (1-4): ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Nama Pasien: ");
                    String namaP = input.nextLine();
                    System.out.print("Penyakit: ");
                    String penyakit = input.nextLine();
                    System.out.print("Nomer Kamar: ");
                    String noKamar = input.nextLine();
                    System.out.print("Nomer KTP: ");
                    int ktp = input.nextInt();
                    input.nextLine();
                    System.out.print("Nama Dokter: ");
                    String namaD = input.nextLine();
                    System.out.print("Spesialis: ");
                    String spesialis = input.nextLine();

                    pasien[pasienCount] = new Pasien(namaP, penyakit, noKamar, ktp);
                    dokter[dokterCount] = new Dokter(namaD, spesialis);
                    pasienCount++;
                    dokterCount++;
                    break;
                case 2:
                   
                    System.out.println("Update functionality not yet implemented.");
                    break;
                case 3:
                    System.out.println("Data Rumah Sakit: " + rs.namaRS);
                    for (int i = 0; i < pasienCount; i++) {
                        pasien[i].tampil();
                        dokter[i].tampil();
                        System.out.println("----");
                    }
                    break;
                case 4:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 4);
        input.close();
    }
}