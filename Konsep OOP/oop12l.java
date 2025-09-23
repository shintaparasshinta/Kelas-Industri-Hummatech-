import java.util.Scanner;

abstract class Timbangan {
    double berat;
    double tinggi;
    int jenisKelamin; 

    Timbangan(double berat, double tinggi, int jenisKelamin) {
        this.berat = berat;
        this.tinggi = tinggi;
        this.jenisKelamin = jenisKelamin;
    }

    abstract double hitungBerat();

    void hasil() {
        double idealWeight = hitungBerat();
        System.out.println("Berat badan ideal kamu yaitu: " + idealWeight + " kg");
        if (idealWeight >= 55 && idealWeight <= 65) {
            System.out.println("Kamu termasuk normal bestie");
        } else {
            System.out.println("Berat badan tidak ideal");
        }
    }
}

class TimbanganDigital extends Timbangan {
    TimbanganDigital(double berat, double tinggi, int jenisKelamin) {
        super(berat, tinggi, jenisKelamin);
    }

    @Override
    double hitungBerat() {
        double idealWeight = (jenisKelamin == 1) ? (tinggi - 100) + (tinggi * 0.1) : (tinggi - 100) + (tinggi * 0.1) - 5;
        return idealWeight;
    }
}

class TimbanganAnalog extends Timbangan {
    TimbanganAnalog(int berat, int tinggi, int jenisKelamin) {
        super(berat, tinggi, jenisKelamin);
    }

    @Override
    double hitungBerat() {
        double idealWeight = (jenisKelamin == 1) ? (tinggi - 100) + (tinggi * 0.1) : (tinggi - 100) + (tinggi * 0.1) - 5;
        return idealWeight;
    }
}

public class oop12l {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        System.out.println("Pilih:");
        System.out.println("1. Timbangan Digital");
        System.out.println("2. Timbangan Analog");
        System.out.print("Masukkan pilihan: ");
        pilihan = input.nextInt();

        if (pilihan == 1) {
            System.out.print("Masukkan berat badan kamu, misal 60.7 : ");
            double berat = input.nextDouble();
            System.out.print("Masukkan tinggi badan kamu, misal 179.8 : ");
            double tinggi = input.nextDouble();
            System.out.print("(0) Perempuan (1) Laki-laki : ");
            int jenisKelamin = input.nextInt();
            TimbanganDigital timbanganDigital = new TimbanganDigital(berat, tinggi, jenisKelamin);
            timbanganDigital.hasil();
        } else if (pilihan == 2) {
            System.out.print("Masukkan berat badan kamu, misal 60 : ");
            int berat = input.nextInt();
            System.out.print("Masukkan tinggi badan kamu, misal 179 : ");
            int tinggi = input.nextInt();
            System.out.print("(0) Perempuan (1) Laki-laki : ");
            int jenisKelamin = input.nextInt();
            TimbanganAnalog timbanganAnalog = new TimbanganAnalog(berat, tinggi, jenisKelamin);
            timbanganAnalog.hasil();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
        input.close();
    }
}