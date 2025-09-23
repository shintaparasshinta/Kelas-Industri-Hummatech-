import java.util.Scanner;
class Binatang {
    public void makan() {
        System.out.println("Binatang ini makan.");
    }
    public void berkembangbiak() {
        System.out.println("Binatang ini berkembang biak.");
    }
    public void hidupdi() {
        System.out.println("Binatang ini hidup di tempat tertentu.");
    }
    public void jenishewan() {
        System.out.println("Binatang ini termasuk jenis hewan.");
    }
}
class Gajah extends Binatang {
    @Override
    public void makan() {
        System.out.println("Gajah makan rumput.");
    }
    @Override
    public void berkembangbiak() {
        System.out.println("Gajah berkembang biak dengan beranak.");
    }
    @Override
    public void hidupdi() {
        System.out.println("Gajah hidup di darat.");
    }
    @Override
    public void jenishewan() {
        System.out.println("Gajah termasuk binatang herbivora.");
    }
}
class Kelinci extends Binatang {
    @Override
    public void makan() {
        System.out.println("Kelinci makan sayuran.");
    }
    @Override
    public void berkembangbiak() {
        System.out.println("Kelinci berkembang biak dengan beranak.");
    }
    @Override
    public void hidupdi() {
        System.out.println("Kelinci hidup di darat.");
    }
    @Override
    public void jenishewan() {
        System.out.println("Kelinci termasuk binatang herbivora.");
    }
}
class Burung extends Binatang {
    @Override
    public void makan() {
        System.out.println("Burung makan biji-bijian.");
    }
    @Override
    public void berkembangbiak() {
        System.out.println("Burung berkembang biak dengan bertelur.");
    }
    @Override
    public void hidupdi() {
        System.out.println("Burung hidup di udara.");
    }
    @Override
    public void jenishewan() {
        System.out.println("Burung termasuk binatang omnivora.");
    }
}
class Kucing extends Binatang {
    @Override
    public void makan() {
        System.out.println("Kucing makan ikan.");
    }

    @Override
    public void berkembangbiak() {
        System.out.println("Kucing berkembang biak dengan beranak.");
    }

    @Override
    public void hidupdi() {
        System.out.println("Kucing hidup di darat.");
    }

    @Override
    public void jenishewan() {
        System.out.println("Kucing termasuk binatang karnivora.");
    }
}
public class oop9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Binatang binatang = null;

        System.out.println("*** Kebon Binatang Surabaya ***");
        System.out.println("1. Gajah");
        System.out.println("2. Kelinci");
        System.out.println("3. Burung");
        System.out.println("4. Kucing");
        System.out.println("5. Keluar");
        System.out.print("Masukkan pilihan (1-5): ");
        
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                binatang = new Gajah();
                break;
            case 2:
                binatang = new Kelinci();
                break;
            case 3:
                binatang = new Burung();
                break;
            case 4:
                binatang = new Kucing();
                break;
            case 5:
                System.out.println("Keluar dari program.");
                return;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }
        System.out.println("\nInfo tentang binatang:");
        binatang.makan();
        binatang.berkembangbiak();
        binatang.hidupdi();
        binatang.jenishewan();
    }
}