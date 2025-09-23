import java.util.Scanner;

interface Control {
    void pindahChanel(int chanel);
    void perbesarVolume();
    void perkecilVolume();
}

class RemoteControl implements Control {
    private String tvType;
    private int volume;
    private String[] chanelList = {"RCTI", "SCTV", "Indosiar", "TransTV", "NET"};
    private int currentChanel;

    public RemoteControl(String tvType) {
        this.tvType = tvType;
        this.volume = 5; 
        this.currentChanel = 0; 
    }

    @Override
    public void pindahChanel(int chanel) {
        if (chanel >= 0 && chanel < chanelList.length) {
            currentChanel = chanel;
            System.out.println("TV " + tvType + " pindah chanel ke : " + chanelList[chanel]);
        } else {
            System.out.println("Chanel tidak valid.");
        }
    }

    @Override
    public void perbesarVolume() {
        if (volume < 10) {
            volume++;
            System.out.println("Volume TV " + tvType + " bertambah menjadi: " + volume);
        } else {
            System.out.println("Volume sudah maksimal.");
        }
    }

    @Override
    public void perkecilVolume() {
        if (volume > 0) {
            volume--;
            System.out.println("Volume TV " + tvType + " berkurang menjadi: " + volume);
        } else {
            System.out.println("Volume sudah minimal.");
        }
    }
}

public class oop15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Menu:");
        System.out.println("1. Pindah Chanel");
        System.out.println("2. Perbesar Volume");
        System.out.println("3. Perkecil Volume");
        System.out.print("Pilih menu: ");
        int menu = scanner.nextInt();

        System.out.println("\nPilih TV:");
        System.out.println("1. Samsung");
        System.out.println("2. Polytron");
        System.out.print("Pilih TV: ");
        int tvChoice = scanner.nextInt();

        String tvType = (tvChoice == 1) ? "Samsung" : "Polytron";
        RemoteControl remote = new RemoteControl(tvType);

        switch (menu) {
            case 1:
                System.out.print("Masukkan Chanel [0 - 4]: ");
                int chanel = scanner.nextInt();
                remote.pindahChanel(chanel);
                break;
            case 2:
                remote.perbesarVolume();
                break;
            case 3:
                remote.perkecilVolume();
                break;
            default:
                System.out.println("Menu tidak valid.");
        }

        scanner.close();
    }
}