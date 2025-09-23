import java.util.Scanner;

abstract class Binatang {
    abstract void makan();
    abstract void berkembangbiak();
    abstract void hidup();
}

class Gajah extends Binatang {
    @Override
    void makan() {
        System.out.println("Makan rumput");
    }

    @Override
    void berkembangbiak() {
        System.out.println("Berkembang biak dengan beranak");
    }

    @Override
    void hidup() {
        System.out.println("Hidup di darat");
    }
}

class Kelinci extends Binatang {
    @Override
    void makan() {
        System.out.println("Makan wortel");
    }

    @Override
    void berkembangbiak() {
        System.out.println("Berkembang biak dengan beranak");
    }

    @Override
    void hidup() {
        System.out.println("Hidup di darat");
    }
}

class Burung extends Binatang {
    @Override
    void makan() {
        System.out.println("Makan biji-bijian");
    }

    @Override
    void berkembangbiak() {
        System.out.println("Berkembang biak dengan bertelur");
    }

    @Override
    void hidup() {
        System.out.println("Hidup di udara dan darat");
    }
}

class Kucing extends Binatang {
    @Override
    void makan() {
        System.out.println("Makan ikan");
    }

    @Override
    void berkembangbiak() {
        System.out.println("Berkembang biak dengan beranak");
    }

    @Override
    void hidup() {
        System.out.println("Hidup di darat");
    }
}

public class oop13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Gajah gajah = new Gajah();
        Kelinci kelinci = new Kelinci();
        Burung burung = new Burung();
        Kucing kucing = new Kucing();
        int pilihan;

        do {
            System.out.println("\n*** Kebun Binatang Surabaya ***");
            System.out.println("1. Gajah");
            System.out.println("2. Kelinci");
            System.out.println("3. Burung");
            System.out.println("4. Kucing");
            System.out.println("5. Keluar");
            System.out.print("Masukkan pilihan: ");

            if (input.hasNextInt()) {
                pilihan = input.nextInt();
                switch (pilihan) {
                    case 1:
                        System.out.println("Info gajah madagaskar:");
                        gajah.makan();
                        gajah.berkembangbiak();
                        gajah.hidup();
                        System.out.println("Termasuk binatang herbivora");
                        break;
                    case 2:
                        System.out.println("Info kelinci:");
                        kelinci.makan();
                        kelinci.berkembangbiak();
                        kelinci.hidup();
                        break;
                    case 3:
                        System.out.println("Info burung:");
                        burung.makan();
                        burung.berkembangbiak();
                        burung.hidup();
                        break;
                    case 4:
                        System.out.println("Info kucing:");
                        kucing.makan();
                        kucing.berkembangbiak();
                        kucing.hidup();
                        break;
                    case 5:
                        System.out.println("Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } else {
                System.out.println("Input tidak valid. Masukkan angka (1-5).");
                input.next(); 
                pilihan = 0; 
            }
        } while (pilihan != 5);
        input.close();
    }
}